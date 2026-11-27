package com.aichat.app.gemapp.core.ai;

import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import reactor.core.publisher.Mono;

@Service
public class AiProvider {

    private final WebClient webClient;
    private final String apiKey;
    private final String model;

    public AiProvider(WebClient geminiWebClient,
                      @Value("${app.ai.gemini.api-key:}") String apiKey,
                      @Value("${app.ai.gemini.model:gemini-2.5-flash}") String model) {
        this.webClient = geminiWebClient;
        this.apiKey = apiKey;
        this.model = model;
    }

    public Mono<String> chat(String message) {
        if (apiKey == null || apiKey.isBlank()) {
            return Mono.just("AI replies: \"" + message + "\" (configure GEMINI_API_KEY to enable real AI)");
        }

        Map<String, Object> contents = Map.of(
                "contents", new Object[] {
                        Map.of("parts", new Object[] {
                                Map.of("text", message)
                        })
                },
                "generationConfig", Map.of(
                        "temperature", 0.7,
                        "maxOutputTokens", 512));

        return webClient.post()
                .uri(uriBuilder -> uriBuilder
                        .path("/models/{model}:generateContent")
                        .queryParam("key", apiKey)
                        .build(model))
                .bodyValue(contents)
                .retrieve()
                .bodyToMono(Map.class)
                .map(response -> extractText(response))
                .onErrorResume(ex -> Mono.just("AI is unavailable right now. Try again later."));
    }

    @SuppressWarnings("unchecked")
    private String extractText(Map<String, Object> response) {
        try {
            java.util.List<Map<String, Object>> candidates =
                    (java.util.List<Map<String, Object>>) response.get("candidates");
            if (candidates == null || candidates.isEmpty()) {
                return "No response from AI.";
            }
            Map<String, Object> content = (Map<String, Object>) candidates.get(0).get("content");
            java.util.List<Map<String, Object>> parts =
                    (java.util.List<Map<String, Object>>) content.get("parts");
            if (parts == null || parts.isEmpty()) {
                return "No response from AI.";
            }
            return (String) parts.get(0).get("text");
        } catch (Exception e) {
            return "Unable to parse AI response.";
        }
    }
}
