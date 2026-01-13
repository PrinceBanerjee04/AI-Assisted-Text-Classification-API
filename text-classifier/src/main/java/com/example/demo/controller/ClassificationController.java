package com.example.demo.controller;

import com.example.demo.model.ClassificationRequest;
import com.example.demo.model.ClassificationResponse;
import com.example.demo.service.AIClassificationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class ClassificationController {

    private final AIClassificationService aiService;

    public ClassificationController(AIClassificationService aiService) {
        this.aiService = aiService;
    }

    @PostMapping("/classify")
    public ResponseEntity<?> classify(@RequestBody ClassificationRequest request) {

        if (request.getText() == null || request.getText().trim().isEmpty()) {
            return ResponseEntity
                    .badRequest()
                    .body(Map.of("error", "Text input is required"));
        }

        ClassificationResponse response =
                aiService.classifyText(request.getText());

        return ResponseEntity.ok(response);
    }
}