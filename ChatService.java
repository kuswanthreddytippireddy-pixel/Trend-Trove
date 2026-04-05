package com.trendtrove.service;

import com.trendtrove.model.Product;
import com.trendtrove.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.*;

import java.util.*;

@Service
public class ChatService {

    @Value("${anthropic.api.key}")
    private String apiKey;

    @Value("${anthropic.api.url}")
    private String apiUrl;

    @Value("${anthropic.model}")
    private String model;

    private final ProductRepository productRepository;
    private final RestTemplate restTemplate;

    public ChatService(ProductRepository productRepository) {
        this.productRepository = productRepository;
        this.restTemplate = new RestTemplate();
    }

    public String chat(String userMessage) {
        // ── 1. Build a dynamic system prompt with live product data ──
        String systemPrompt = buildSystemPrompt();

        // ── 2. Build the request body for Anthropic API ──
        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("model", model);
        requestBody.put("max_tokens", 512);
        requestBody.put("system", systemPrompt);
        requestBody.put("messages", List.of(
            Map.of("role", "user", "content", userMessage)
        ));

        // ── 3. Set headers ──
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("x-api-key", apiKey);
        headers.set("anthropic-version", "2023-06-01");

        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(requestBody, headers);

        try {
            // ── 4. Call Claude API ──
            ResponseEntity<Map> response = restTemplate.exchange(
                apiUrl, HttpMethod.POST, entity, Map.class
            );

            // ── 5. Extract the text reply ──
            Map body = response.getBody();
            List<Map<String, Object>> content = (List<Map<String, Object>>) body.get("content");
            return (String) content.get(0).get("text");

        } catch (Exception e) {
            return "Sorry, I'm having trouble right now. Please try again shortly or contact us at support@trendtrove.com";
        }
    }

    // ── Build a system prompt that includes live product catalog ──
    private String buildSystemPrompt() {
        List<Product> products = productRepository.findAll();

        StringBuilder productList = new StringBuilder();
        for (Product p : products) {
            productList.append(String.format("- %s (Category: %s, Price: ₹%.0f)%n",
                p.getName(), p.getCategory(), p.getPrice()));
        }

        return """
            You are Treva, a friendly and helpful customer support assistant for Trend-Trove,
            a fashion ecommerce store based in India. You help customers with:
            - Finding products by category (Men, Women, Kids, Accessories)
            - Answering questions about prices, availability, and shipping
            - Returns & exchange policy (7 days return, 14 days exchange)
            - Order tracking (ask for order ID)
            - General fashion advice

            Store details:
            - Shipping: Worldwide, free shipping above ₹999
            - Payment: UPI, Cards, COD available
            - Return Policy: 7 days from delivery

            Current product catalog:
            """ + productList.toString() + """

            Keep your replies short, friendly, and helpful.
            Always respond in the same language the customer uses.
            If you don't know something specific, ask the customer to share their order ID
            or contact support@trendtrove.com.
            """;
    }
}
