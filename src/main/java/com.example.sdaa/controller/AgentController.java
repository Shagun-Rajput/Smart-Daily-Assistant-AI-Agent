package com.example.sdaa.controller;

import com.example.sdaa.record.AgentRequest;
import com.example.sdaa.record.AgentResponse;
import com.example.sdaa.service.AgentService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author Shagun-Rajput
 */
@RestController
public class AgentController {
    private static final Logger logger = LoggerFactory.getLogger(AgentController.class);
    private final AgentService agentService;

    public AgentController(AgentService agentService) {
        this.agentService = agentService;
    }

    @PostMapping("/agent")
    public AgentResponse interactWithAgent(@RequestBody AgentRequest request) {
        logger.info("***** Agent request received for session: {}", request.sessionId());
        AgentResponse response = agentService.processAgentRequest(request);
        logger.info("***** Agent response generated for session: {}", request.sessionId());
        return response;
    }
}
