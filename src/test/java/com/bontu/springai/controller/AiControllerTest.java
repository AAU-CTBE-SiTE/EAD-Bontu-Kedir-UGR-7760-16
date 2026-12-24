package com.bontu.springai.controller;

import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.bontu.springai.service.AiService;
import com.bontu.springai.service.AiServiceException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;

@WebMvcTest(AiController.class)
class AiControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private AiService aiService;

    @Test
    void returnsAnswerForValidQuestion() throws Exception {
        when(aiService.ask("What is Java?")).thenReturn("A programming language.");

        send("{\"question\":\"What is Java?\"}")
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.answer").value("A programming language."));
    }

    @Test
    void rejectsBlankQuestion() throws Exception {
        send("{\"question\":\"   \"}")
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.detail").value("question must not be blank"));

        verifyNoInteractions(aiService);
    }

    @Test
    void rejectsMissingQuestion() throws Exception {
        send("{}").andExpect(status().isBadRequest());

        verifyNoInteractions(aiService);
    }

    @Test
    void rejectsMalformedJson() throws Exception {
        send("{not json").andExpect(status().isBadRequest());

        verifyNoInteractions(aiService);
    }

    @Test
    void returnsServiceUnavailableWhenAiFails() throws Exception {
        when(aiService.ask("Hello")).thenThrow(new AiServiceException("failed"));

        send("{\"question\":\"Hello\"}").andExpect(status().isServiceUnavailable());
    }

    private ResultActions send(String json) throws Exception {
        return mockMvc.perform(post("/api/ai/chat")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json));
    }
}
