package com.bontu.springai.dto;

import jakarta.validation.constraints.NotBlank;

public record ChatRequest(
        @NotBlank(message = "question must not be blank") String question) {
}
