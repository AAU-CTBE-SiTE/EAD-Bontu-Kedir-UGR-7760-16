package com.bontu.springai.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.RETURNS_DEEP_STUBS;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.ai.chat.client.ChatClient;

class AiServiceTest {

    private ChatClient chatClient;
    private AiService aiService;

    @BeforeEach
    void setUp() {
        chatClient = mock(ChatClient.class, RETURNS_DEEP_STUBS);
        ChatClient.Builder builder = mock(ChatClient.Builder.class);
        when(builder.build()).thenReturn(chatClient);
        aiService = new AiService(builder);
    }

    @Test
    void returnsTheModelAnswer() {
        when(chatClient.prompt().user("What is Java?").call().content())
                .thenReturn("A programming language.");

        assertEquals("A programming language.", aiService.ask("What is Java?"));
    }

    @Test
    void rejectsAnEmptyAnswer() {
        when(chatClient.prompt().user("Hello").call().content()).thenReturn("");

        assertThrows(AiServiceException.class, () -> aiService.ask("Hello"));
    }

    @Test
    void wrapsModelFailures() {
        when(chatClient.prompt().user("Hello").call().content())
                .thenThrow(new IllegalStateException("connection refused"));

        assertThrows(AiServiceException.class, () -> aiService.ask("Hello"));
    }
}
