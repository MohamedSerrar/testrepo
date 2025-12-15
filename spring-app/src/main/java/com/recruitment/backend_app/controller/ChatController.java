package com.recruitment.backend_app.controller;

import com.recruitment.backend_app.dto.MessageDto.*;
import com.recruitment.backend_app.service.MessageService;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

@Controller
public class ChatController {

    private final SimpMessagingTemplate messagingTemplate;
    private final MessageService messageService;

    public ChatController(SimpMessagingTemplate messagingTemplate, MessageService messageService) {
        this.messagingTemplate = messagingTemplate;
        this.messageService = messageService;
    }

    @MessageMapping("/chat.send")
    public void sendMessage(@Payload ChatMessage chatMessage) {
        ChatNotification notification = messageService.sendMessage(chatMessage);
        
        Long recipientId = messageService.getRecipientId(chatMessage.conversationId(), chatMessage.senderId());
        
        messagingTemplate.convertAndSend(
                "/topic/conversation/" + chatMessage.conversationId(),
                notification
        );
        
        messagingTemplate.convertAndSend(
                "/queue/user/" + recipientId + "/notifications",
                notification
        );
    }
}
