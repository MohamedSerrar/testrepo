package com.recruitment.backend_app.dto;

import java.time.LocalDateTime;

public class MessageDto {

    // Request DTOs
    public record SendMessageRequest(Long conversationId, String content) {}
    
    public record StartConversationRequest(Long recipientId, Long applicationId, String initialMessage) {}

    // Response DTOs
    public record MessageResponse(
        Long id,
        Long conversationId,
        Long senderId,
        String senderName,
        String content,
        LocalDateTime sentAt,
        boolean isRead
    ) {}

    public record ConversationResponse(
        Long id,
        Long applicantId,
        String applicantName,
        Long recruiterId,
        String recruiterName,
        Long applicationId,
        LocalDateTime lastMessageAt,
        long unreadCount
    ) {}

    // WebSocket DTOs
    public record ChatMessage(
        Long conversationId,
        Long senderId,
        String content
    ) {}

    public record ChatNotification(
        Long conversationId,
        Long senderId,
        String senderName,
        String content,
        LocalDateTime sentAt
    ) {}
}
