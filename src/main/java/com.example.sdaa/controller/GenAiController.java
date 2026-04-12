package com.example.sdaa.controller;

import com.example.sdaa.record.GenAiAppRequest;
import com.example.sdaa.service.GenAiService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author Shagun-Rajput
 */
@RestController
public class GenAiController {
    private static final Logger logger = LoggerFactory.getLogger(GenAiController.class);
    private final GenAiService genAiService;

    public GenAiController(GenAiService genAiService) {
        this.genAiService = genAiService;
    }

    @PostMapping("/ask-ai")
    public String chat(@RequestBody GenAiAppRequest request) {
        logger.info("***** Request recieved for ask-ai...");
        String response =  genAiService.getAiResponse(request);
        logger.info("***** Request Successfully get ai response....");
        return response;
    }

}
