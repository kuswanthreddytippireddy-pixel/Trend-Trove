package com.trendtrove.controller;

import com.trendtrove.model.ChatRequest;
import com.trendtrove.service.ChatService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/chat")
@CrossOrigin(origins = "*") // allow the chat widget to call this
public class ChatController {

    private final ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    // POST /api/chat
    // Body: { "message": "Do you have kids shoes?" }
    // Response: { "reply": "Yes! We have Kids Shoes at ₹399..." }
    @PostMapping
    public ResponseEntity<Map<String, String>> chat(@RequestBody ChatRequest request) {
        if (request.getMessage() == null || request.getMessage().isBlank()) {
            return ResponseEntity.badRequest()
                .body(Map.of("error", "Message cannot be empty"));
        }

        String reply = chatService.chat(request.getMessage());
        return ResponseEntity.ok(Map.of("reply", reply));
    }
}
