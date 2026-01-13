package com.example.demo.service;

import com.example.demo.model.ClassificationResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;
import java.util.Map;

@Service
public class AIClassificationService {

    @Value("${openai.api.key}")
    private String apiKey;

    private final WebClient webClient = WebClient.builder()
            .baseUrl("https://api.openai.com/v1/chat/completions")
            .build();

    public ClassificationResponse classifyText(String text) {

        String prompt = """
        Classify the following text into one of these categories:
        Complaint, Query, Feedback, or Other.

        Text: "%s"

        Return only the category name.
        """.formatted(text);

        Map<String, Object> requestBody = Map.of(
                "model", "gpt-4o-mini",
                "messages", List.of(
                        Map.of("role", "user", "content", prompt)
                )
        );

        Map response = webClient.post()
                .header("Authorization", "Bearer " + apiKey)
                .header("Content-Type", "application/json")
                .bodyValue(requestBody)
                .retrieve()
                .bodyToMono(Map.class)
                .block();

        List choices = (List) response.get("choices");
        Map firstChoice = (Map) choices.get(0);
        Map message = (Map) firstChoice.get("message");

        String category = message.get("content").toString().trim();

        double confidence = switch (category) {
            case "Complaint" -> 0.85;
            case "Query" -> 0.80;
            case "Feedback" -> 0.75;
            default -> 0.60;
        };

        return new ClassificationResponse(category, confidence);
    }
}