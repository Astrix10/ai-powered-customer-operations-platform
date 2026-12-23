package com.astrix10.customerops.ai;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

/** Calls the AI service through a narrow, replaceable HTTP client boundary. */
@Component
public class AiClassificationClient {
    private final RestClient client;
    public AiClassificationClient(RestClient.Builder builder,
            @Value("${app.ai-service-url:http://localhost:8000}") String baseUrl) {
        this.client = builder.baseUrl(baseUrl).build();
    }
    public ClassificationResult classify(String subject, String description) {
        return client.post().uri("/api/ai/classify")
                .body(new ClassificationRequest(subject, description))
                .retrieve().body(ClassificationResult.class);
    }
    public record ClassificationRequest(String subject, String description) {}
    public record ClassificationResult(String category, String priority, String sentiment,
            java.util.List<String> recommendedActions, boolean requiresHumanApproval, String model) {}
}
