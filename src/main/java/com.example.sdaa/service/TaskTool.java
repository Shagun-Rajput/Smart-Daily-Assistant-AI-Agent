package com.example.sdaa.service;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * @author @Shagun-Rajput
 */
@Component
public class TaskTool {

    private final List<String> tasks = new ArrayList<>();
    @Tool
    public synchronized void addTask(String task) {
        tasks.add(task);
    }
    @Tool
    public synchronized List<String> listTasks() {
        return Collections.unmodifiableList(new ArrayList<>(tasks));
    }
    @Tool
    public synchronized void clearTasks() {
        tasks.clear();
    }
    @Tool
    public synchronized void completeTask(String taskName) {
        tasks.remove(taskName);
    }
}
