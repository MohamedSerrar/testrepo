package com.recruitment.backend_app.service;

import com.recruitment.backend_app.dto.MessageDto.*;
import com.recruitment.backend_app.model.Conversation;
import com.recruitment.backend_app.model.Message;
import com.recruitment.backend_app.model.User;
import com.recruitment.backend_app.repository.ConversationRepository;
import com.recruitment.backend_app.repository.MessageRepository;
import com.recruitment.backend_app.repository.UserRepository;
import com.recruitment.backend_app.repository.ApplicationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class MessageService {

    private final MessageRepository messageRepository;
    private final ConversationRepository conversationRepository;
    private final UserRepository userRepository;
    private final ApplicationRepository applicationRepository;

    public MessageService(MessageRepository messageRepository,
                          ConversationRepository conversationRepository,
                          UserRepository userRepository,
                          ApplicationRepository applicationRepository) {
        this.messageRepository = messageRepository;
        this.conversationRepository = conversationRepository;
        this.userRepository = userRepository;
        this.applicationRepository = applicationRepository;
    }

    public ConversationResponse startConversation(Long senderId, StartConversationRequest request) {
        User sender = userRepository.findById(senderId)
                .orElseThrow(() -> new RuntimeException("Sender not found"));
        User recipient = userRepository.findById(request.recipientId())
                .orElseThrow(() -> new RuntimeException("Recipient not found"));

        User applicant = sender.getRole() == User.Role.APPLICANT ? sender : recipient;
        User recruiter = sender.getRole() == User.Role.RECRUITER ? sender : recipient;

        Conversation conversation = conversationRepository
                .findByApplicantAndRecruiter(applicant, recruiter)
                .orElseGet(() -> {
                    Conversation newConv = new Conversation();
                    newConv.setApplicant(applicant);
                    newConv.setRecruiter(recruiter);
                    if (request.applicationId() != null) {
                        applicationRepository.findById(request.applicationId())
                                .ifPresent(newConv::setApplication);
                    }
                    return conversationRepository.save(newConv);
                });

        if (request.initialMessage() != null && !request.initialMessage().isBlank()) {
            saveMessage(conversation, sender, request.initialMessage());
        }

        return toConversationResponse(conversation, senderId);
    }

    public List<ConversationResponse> getConversations(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        return conversationRepository.findByUser(user).stream()
                .map(c -> toConversationResponse(c, userId))
                .toList();
    }

    public List<MessageResponse> getMessages(Long conversationId, Long userId) {
        Conversation conversation = conversationRepository.findById(conversationId)
                .orElseThrow(() -> new RuntimeException("Conversation not found"));

        messageRepository.markAsRead(conversation, userId);

        return messageRepository.findByConversationOrderBySentAtAsc(conversation).stream()
                .map(this::toMessageResponse)
                .toList();
    }

    public ChatNotification sendMessage(ChatMessage chatMessage) {
        Conversation conversation = conversationRepository.findById(chatMessage.conversationId())
                .orElseThrow(() -> new RuntimeException("Conversation not found"));
        User sender = userRepository.findById(chatMessage.senderId())
                .orElseThrow(() -> new RuntimeException("Sender not found"));

        Message message = saveMessage(conversation, sender, chatMessage.content());

        return new ChatNotification(
                conversation.getId(),
                sender.getId(),
                sender.getFirstName() + " " + sender.getLastName(),
                message.getContent(),
                message.getSentAt()
        );
    }

    public Long getRecipientId(Long conversationId, Long senderId) {
        Conversation conversation = conversationRepository.findById(conversationId)
                .orElseThrow(() -> new RuntimeException("Conversation not found"));
        
        return conversation.getApplicant().getId().equals(senderId)
                ? conversation.getRecruiter().getId()
                : conversation.getApplicant().getId();
    }

    private Message saveMessage(Conversation conversation, User sender, String content) {
        Message message = new Message();
        message.setConversation(conversation);
        message.setSender(sender);
        message.setContent(content);
        
        conversation.setLastMessageAt(LocalDateTime.now());
        conversationRepository.save(conversation);
        
        return messageRepository.save(message);
    }

    private ConversationResponse toConversationResponse(Conversation c, Long userId) {
        return new ConversationResponse(
                c.getId(),
                c.getApplicant().getId(),
                c.getApplicant().getFirstName() + " " + c.getApplicant().getLastName(),
                c.getRecruiter().getId(),
                c.getRecruiter().getFirstName() + " " + c.getRecruiter().getLastName(),
                c.getApplication() != null ? c.getApplication().getId() : null,
                c.getLastMessageAt(),
                messageRepository.countUnread(c.getId(), userId)
        );
    }

    private MessageResponse toMessageResponse(Message m) {
        return new MessageResponse(
                m.getId(),
                m.getConversation().getId(),
                m.getSender().getId(),
                m.getSender().getFirstName() + " " + m.getSender().getLastName(),
                m.getContent(),
                m.getSentAt(),
                m.isRead()
        );
    }
}
