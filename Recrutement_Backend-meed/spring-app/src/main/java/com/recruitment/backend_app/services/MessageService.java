package com.recruitment.backend_app.services;

import com.recruitment.backend_app.dtos.message.SendMessageRequest;
import com.recruitment.backend_app.dtos.message.SendMessageRequest;
import java.util.List;

public interface MessageService {
    void sendMessage(SendMessageRequest req, Long senderId);
    List<?> getConversation(Long applicationId, int page, int size);
    void markAsRead(Long messageId, Long userId);
    long countUnread(Long userId);
}
