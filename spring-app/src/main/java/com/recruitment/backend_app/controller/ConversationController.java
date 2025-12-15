package com.recruitment.backend_app.controller;

import com.recruitment.backend_app.dto.MessageDto.*;
import com.recruitment.backend_app.service.MessageService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/conversations")
public class ConversationController {

    private final MessageService messageService;

    public ConversationController(MessageService messageService) {
        this.messageService = messageService;
    }

    @PostMapping
    public ResponseEntity<ConversationResponse> startConversation(
            @RequestHeader("X-User-Id") Long userId,
            @RequestBody StartConversationRequest request) {
        return ResponseEntity.ok(messageService.startConversation(userId, request));
    }

    @GetMapping
    public ResponseEntity<List<ConversationResponse>> getConversations(
            @RequestHeader("X-User-Id") Long userId) {
        return ResponseEntity.ok(messageService.getConversations(userId));
    }

    @GetMapping("/{conversationId}/messages")
    public ResponseEntity<List<MessageResponse>> getMessages(
            @PathVariable Long conversationId,
            @RequestHeader("X-User-Id") Long userId) {
        return ResponseEntity.ok(messageService.getMessages(conversationId, userId));
    }
}
