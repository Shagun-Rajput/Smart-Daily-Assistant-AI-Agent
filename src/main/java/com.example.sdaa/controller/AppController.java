package com.example.sdaa.controller;

import com.example.sdaa.record.AppRequest;
import com.example.sdaa.record.AppResponse;
import com.example.sdaa.service.AiAppService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author Shagun-Rajput
 */
@RestController
public class AppController {
    private final AiAppService aiAppService;

    public AppController(AiAppService aiAppService) {
        this.aiAppService = aiAppService;
    }

    @PostMapping("/ask-ai")
    public String chat(@RequestBody AppRequest request) {
        return aiAppService.getAiResponse(request);
    }

}
