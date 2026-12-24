package com.bontu.springai.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class AiService {

    private final ChatClient chatClient;

    public AiService(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
    }

    public String ask(String question) {
        String answer;
        try {
            answer = chatClient.prompt()
                    .user(question)
                    .call()
                    .content();
        } catch (RuntimeException ex) {
            throw new AiServiceException("The AI model request failed", ex);
        }

        if (answer == null || answer.isBlank()) {
            throw new AiServiceException("The AI model returned an empty answer");
        }
        return answer;
    }
}
