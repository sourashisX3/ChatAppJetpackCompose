package com.aichat.app.gemapp.modules.ai.controller;

import com.aichat.app.gemapp.core.ai.AiProvider;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/v1/ai")
public class AiController {

    private final AiProvider aiProvider;

    public AiController(AiProvider aiProvider) {
        this.aiProvider = aiProvider;
    }

    public record ChatRequest(String message) {
    }

    public record ChatResponse(String reply) {
    }

    @PostMapping("/chat")
    public Mono<ChatResponse> chat(@RequestBody ChatRequest request) {
        String message = request.message != null ? request.message : "";
        return aiProvider.chat(message)
                .map(ChatResponse::new);
    }
}
