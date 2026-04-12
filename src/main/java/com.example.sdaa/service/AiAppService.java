package com.example.sdaa.service;

import com.example.sdaa.record.AppRequest;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

/**
 * @author Shagun-Rajput
 */
@Service
public class AiAppService {

    private final ChatClient chatClient;

    public AiAppService(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    public String getAiResponse(AppRequest appRequest) {
        return chatClient
                .prompt(appRequest.message())
                .call()
                .content();
    }
}