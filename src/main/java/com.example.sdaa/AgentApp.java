package com.example.sdaa;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.model.openai.autoconfigure.OpenAiAudioSpeechAutoConfiguration;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * @author @Shagun-Rajput
 */
@SpringBootApplication(
        exclude = OpenAiAudioSpeechAutoConfiguration.class
)
public class AgentApp {
    private static Logger logger = LoggerFactory.getLogger(AgentApp.class);
    public static void main(String[] args) {
        SpringApplication.run(AgentApp.class, args);
        logger.info("***** GenAI application started!!");

    }
}
