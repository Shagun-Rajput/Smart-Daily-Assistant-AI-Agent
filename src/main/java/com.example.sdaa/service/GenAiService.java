package com.example.sdaa.service;

import com.example.sdaa.record.GenAiAppRequest;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

/**
 * @author Shagun-Rajput
 */
@Service
public class GenAiService {

    private final ChatClient chatClient;

    public GenAiService(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    public String getAiResponse(GenAiAppRequest genAiAppRequest) {
        return chatClient
                .prompt(genAiAppRequest.message())
                .call()
                .content();
    }
}