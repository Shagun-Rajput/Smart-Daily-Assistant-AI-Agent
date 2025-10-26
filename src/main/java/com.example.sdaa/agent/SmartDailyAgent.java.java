package com.example.sdaa.agent;


import com.embabel.agent.api.annotation.*;
import com.embabel.agent.annotations.Agent;
import com.embabel.agent.annotations.Action;
import com.embabel.agent.api.annotation.AchievesGoal;
import com.embabel.agent.api.prompt.PromptRunner;
import com.example.sdaa.domain.DailySummary;
import com.example.sdaa.domain.UserInput;
import com.example.sdaa.service.MemoryStore;
import com.example.sdaa.service.TaskTool;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.List;
/**
 * @author @Shagun-Rajput
 */
@Agent(name = "smart-daily-agent", description = "Captures daily notes, summarizes your day, and manages simple tasks.")
@Component
public class SmartDailyAgent {

    private final MemoryStore memory;
    private final TaskTool taskTool;

    @Value("classpath:prompt-templates/daily-summary.txt")
    private Resource dailySummaryTemplate;

    @Value("classpath:prompt-templates/task-response.txt")
    private Resource taskResponseTemplate;

    public SmartDailyAgent(MemoryStore memory, TaskTool taskTool) {
        this.memory = memory;
        this.taskTool = taskTool;
    }

    // --- ACTION: record daily log (no LLM required) ---
    @Action(description = "Record a log or note for the current day.")
    public String recordLog(String text) {
        var userInput = new UserInput(text, Instant.now());
        memory.storeLog(formatUserInput(userInput));
        return "📝 Logged: " + text;
    }

    // --- ACTION: summarize the day using LLM ---
    @Action(description = "Summarize the day's logs using LLM.")
    @AchievesGoal(description = "Produce a friendly summary of the day's activities.")
    public DailySummary summarizeDay() {
        List<String> logs = memory.getAllLogs();
        if (logs.isEmpty()) {
            return new DailySummary(List.of("No logs yet. Start by telling me what you did today."));
        }

        String combined = String.join("\n", logs);
        String template = resourceToString(dailySummaryTemplate);
        String prompt = String.format(template, combined);

        // Uses Embabel’s PromptRunner to get an object back
        return PromptRunner
                .usingLlm()
                .createObject(prompt, DailySummary.class);
    }

    // --- ACTION: manage tasks ---
    @Action(description = "Interpret a user's task request and take action.")
    public String manageTasks(String userRequest) {
        String template = resourceToString(taskResponseTemplate);
        String prompt = String.format(template, userRequest);

        // Get LLM interpretation of user request
        String llmResponse = PromptRunner
                .usingLlm()
                .createString(prompt);

        // Simple keyword-based task management based on LLM output
        if (llmResponse.toLowerCase().contains("add")) {
            String taskName = extractTaskName(llmResponse);
            taskTool.addTask(taskName);
            return "✅ Task added: " + taskName;
        } else if (llmResponse.toLowerCase().contains("list")) {
            var tasks = taskTool.listTasks();
            return tasks.isEmpty()
                    ? "No tasks found."
                    : "🗒️ Your tasks:\n" + String.join("\n", tasks);
        } else if (llmResponse.toLowerCase().contains("done") || llmResponse.toLowerCase().contains("complete")) {
            String taskName = extractTaskName(llmResponse);
            taskTool.completeTask(taskName);
            return "🎯 Marked as done: " + taskName;
        }

        return "🤖 Sorry, I didn’t quite get that task request.";
    }

    // --- UTIL METHODS ---

    private String formatUserInput(UserInput input) {
        return String.format("[%s] %s", input.timestamp(), input.content());
    }

    private String resourceToString(Resource resource) {
        try (var stream = resource.getInputStream()) {
            return new String(stream.readAllBytes(), StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new RuntimeException("Failed to read resource: " + resource.getFilename(), e);
        }
    }

    private String extractTaskName(String llmResponse) {
        // Very simple heuristic for demo
        String[] words = llmResponse.split("\\s+");
        for (int i = 0; i < words.length; i++) {
            if (words[i].equalsIgnoreCase("task") && i + 1 < words.length) {
                return words[i + 1];
            }
        }
        return "Unnamed task";
    }
}
