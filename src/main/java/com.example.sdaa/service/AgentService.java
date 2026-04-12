package com.example.sdaa.service;

import com.example.sdaa.record.AgentRequest;
import com.example.sdaa.record.AgentResponse;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.memory.InMemoryChatMemoryRepository;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.stereotype.Service;

/**
 * Autonomous Smart Deal Finder AI Agent powered by Spring AI.
 */

@Service
public class AgentService {

    private final ChatClient chatClient;
    private final ChatMemory chatMemory;
    private final DealSearchService dealSearchService;

    public AgentService(ChatModel chatModel,
                        ChatMemory chatMemory,
                        DealSearchService dealSearchService) {

        this.chatMemory = chatMemory;
        this.dealSearchService = dealSearchService;

        this.chatClient = ChatClient.builder(chatModel)
                .defaultTools(dealSearchService)
                .defaultSystem("""
                        You are an autonomous Smart Deal Finder AI Agent.

                        Responsibilities:
                        - Understand user query
                        - Extract category + budget
                        - Use tools for Amazon & Flipkart
                        - Compare and return top 3 results
                        - NEVER hallucinate URLs
                        """)
                .build();
    }

    public AgentResponse processAgentRequest(AgentRequest request) {

        String content = chatClient.prompt()
                .user(request.message())
                .advisors(MessageChatMemoryAdvisor.builder(chatMemory)
                        .conversationId(request.sessionId())
                        .build())
                .call()
                .content();

        return new AgentResponse(content, request.sessionId());
    }
}