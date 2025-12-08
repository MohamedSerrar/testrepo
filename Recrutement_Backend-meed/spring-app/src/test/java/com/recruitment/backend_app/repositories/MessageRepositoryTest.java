package com.recruitment.backend_app.repositories;

import com.recruitment.backend_app.Models.Application;
import com.recruitment.backend_app.Models.Message;
import com.recruitment.backend_app.Models.Message.MessageType;
import com.recruitment.backend_app.Models.User;
import com.recruitment.repository.MessageRepository;
import com.recruitment.repository.MessageRepository.ConversationStats;
import com.recruitment.repository.MessageRepository.MessageSummary;
import com.recruitment.repository.MessageRepository.UserMessageStats;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@ActiveProfiles("test")
@Transactional
class MessageRepositoryTest {

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private MessageRepository messageRepository;

    private User sender;
    private User receiver;
    private Application application;
    private Message message1;
    private Message message2;

    @BeforeEach
    void setUp() {
        sender = new User();
        sender.setEmail("sender@test.com");
        sender = entityManager.persistAndFlush(sender);

        receiver = new User();
        receiver.setEmail("receiver@test.com");
        receiver = entityManager.persistAndFlush(receiver);

        application = new Application();
        application = entityManager.persistAndFlush(application);

        message1 = new Message();
        message1.setContent("First message");
        message1.setSender(sender);
        message1.setReceiver(receiver);
        message1.setApplication(application);
        message1.setIsRead(false);
        message1.setType(MessageType.TEXT);
        message1.setCreatedAt(LocalDateTime.now().minusHours(2));
        message1 = entityManager.persistAndFlush(message1);

        message2 = new Message();
        message2.setContent("Second message");
        message2.setSender(receiver);
        message2.setReceiver(sender);
        message2.setApplication(application);
        message2.setIsRead(true);
        message2.setType(MessageType.TEXT);
        message2.setCreatedAt(LocalDateTime.now().minusHours(1));
        message2 = entityManager.persistAndFlush(message2);

        entityManager.clear();
    }

    @Test
    void findByApplicationOrderByCreatedAtDesc_ShouldReturnPagedMessagesInDescendingOrder() {
        Pageable pageable = PageRequest.of(0, 10);
        
        Page<Message> result = messageRepository.findByApplicationOrderByCreatedAtDesc(application, pageable);
        
        assertThat(result.getContent()).hasSize(2);
        assertThat(result.getContent().get(0).getCreatedAt()).isAfter(result.getContent().get(1).getCreatedAt());
    }

    @Test
    void findByApplicationOrderByCreatedAtAsc_ShouldReturnMessagesInAscendingOrder() {
        List<Message> result = messageRepository.findByApplicationOrderByCreatedAtAsc(application);
        
        assertThat(result).hasSize(2);
        assertThat(result.get(0).getCreatedAt()).isBefore(result.get(1).getCreatedAt());
    }

    @Test
    void findByApplicationId_ShouldReturnMessagesForApplication() {
        List<Message> result = messageRepository.findByApplicationId(application.getId());
        
        assertThat(result).hasSize(2);
        assertThat(result.get(0).getCreatedAt()).isBefore(result.get(1).getCreatedAt());
    }

    @Test
    void findByReceiverAndIsReadFalse_ShouldReturnUnreadMessages() {
        List<Message> result = messageRepository.findByReceiverAndIsReadFalse(receiver);
        
        assertThat(result).hasSize(1);
        assertThat(result.get(0).getContent()).isEqualTo("First message");
    }

    @Test
    void countByReceiverAndIsReadFalse_ShouldReturnUnreadCount() {
        long count = messageRepository.countByReceiverAndIsReadFalse(receiver);
        
        assertThat(count).isEqualTo(1);
    }

    @Test
    void findByApplicationAndIsReadFalseOrderByCreatedAtDesc_ShouldReturnUnreadMessagesForApplication() {
        List<Message> result = messageRepository.findByApplicationAndIsReadFalseOrderByCreatedAtDesc(application);
        
        assertThat(result).hasSize(1);
        assertThat(result.get(0).getIsRead()).isFalse();
    }

    @Test
    void countByApplicationAndIsReadFalse_ShouldReturnUnreadCountForApplication() {
        long count = messageRepository.countByApplicationAndIsReadFalse(application);
        
        assertThat(count).isEqualTo(1);
    }

    @Test
    void findUnreadByApplicationAndReceiver_ShouldReturnUnreadMessagesForReceiverInApplication() {
        List<Message> result = messageRepository.findUnreadByApplicationAndReceiver(
            application.getId(), receiver.getId());
        
        assertThat(result).hasSize(1);
        assertThat(result.get(0).getReceiver().getId()).isEqualTo(receiver.getId());
        assertThat(result.get(0).getIsRead()).isFalse();
    }

    @Test
    void findConversationBetweenUsers_ShouldReturnConversationBetweenTwoUsers() {
        Pageable pageable = PageRequest.of(0, 10);
        
        Page<Message> result = messageRepository.findConversationBetweenUsers(
            sender.getId(), receiver.getId(), pageable);
        
        assertThat(result.getContent()).hasSize(2);
    }

    @Test
    void findBySenderOrReceiverOrderByCreatedAtDesc_ShouldReturnMessagesForUser() {
        Pageable pageable = PageRequest.of(0, 10);
        
        Page<Message> result = messageRepository.findBySenderOrReceiverOrderByCreatedAtDesc(
            sender, sender, pageable);
        
        assertThat(result.getContent()).hasSize(2);
    }

    @Test
    void findDistinctApplicationsByUser_ShouldReturnApplicationsForUser() {
        List<Application> result = messageRepository.findDistinctApplicationsByUser(sender.getId());
        
        assertThat(result).hasSize(1);
        assertThat(result.get(0).getId()).isEqualTo(application.getId());
    }

    @Test
    void searchInConversation_ShouldReturnMessagesContainingKeyword() {
        List<Message> result = messageRepository.searchInConversation(
            application.getId(), "first");
        
        assertThat(result).hasSize(1);
        assertThat(result.get(0).getContent()).containsIgnoringCase("first");
    }

    @Test
    void findByApplicationAndTypeOrderByCreatedAtAsc_ShouldReturnMessagesByType() {
        List<Message> result = messageRepository.findByApplicationAndTypeOrderByCreatedAtAsc(
            application, MessageType.TEXT);
        
        assertThat(result).hasSize(2);
        assertThat(result.get(0).getType()).isEqualTo(MessageType.TEXT);
    }

    @Test
    void findByApplicationAndDateRange_ShouldReturnMessagesInDateRange() {
        LocalDateTime start = LocalDateTime.now().minusHours(3);
        LocalDateTime end = LocalDateTime.now();
        
        List<Message> result = messageRepository.findByApplicationAndDateRange(
            application.getId(), start, end);
        
        assertThat(result).hasSize(2);
    }

    @Test
    void getConversationStats_ShouldReturnStatsForApplication() {
        Optional<ConversationStats> result = messageRepository.getConversationStats(application.getId());
        
        assertThat(result).isPresent();
        assertThat(result.get().totalMessages()).isEqualTo(2);
        assertThat(result.get().unreadMessages()).isEqualTo(1);
    }

    @Test
    void getUserMessageStats_ShouldReturnStatsForUser() {
        Optional<UserMessageStats> result = messageRepository.getUserMessageStats(sender.getId());
        
        assertThat(result).isPresent();
        assertThat(result.get().userEmail()).isEqualTo("sender@test.com");
        assertThat(result.get().totalSent()).isEqualTo(1);
        assertThat(result.get().totalReceived()).isEqualTo(1);
    }

    @Test
    void countByApplication_ShouldReturnMessageCountForApplication() {
        long count = messageRepository.countByApplication(application);
        
        assertThat(count).isEqualTo(2);
    }

    @Test
    void countBySender_ShouldReturnMessageCountForSender() {
        long count = messageRepository.countBySender(sender);
        
        assertThat(count).isEqualTo(1);
    }

    @Test
    void countByReceiver_ShouldReturnMessageCountForReceiver() {
        long count = messageRepository.countByReceiver(receiver);
        
        assertThat(count).isEqualTo(1);
    }

    @Test
    void findMessageSummariesByApplication_ShouldReturnMessageSummaries() {
        List<MessageSummary> result = messageRepository.findMessageSummariesByApplication(application.getId());
        
        assertThat(result).hasSize(2);
        assertThat(result.get(0).senderEmail()).isIn("sender@test.com", "receiver@test.com");
    }

    @Test
    void findTopByApplicationIdOrderByCreatedAtDesc_ShouldReturnLatestMessage() {
        Optional<Message> result = messageRepository.findTopByApplicationIdOrderByCreatedAtDesc(application.getId());
        
        assertThat(result).isPresent();
        assertThat(result.get().getContent()).isEqualTo("Second message");
    }

    @Test
    void findTopByApplicationOrderByCreatedAtDesc_ShouldReturnLatestMessageByApplication() {
        Optional<Message> result = messageRepository.findTopByApplicationOrderByCreatedAtDesc(application);
        
        assertThat(result).isPresent();
        assertThat(result.get().getContent()).isEqualTo("Second message");
    }

    @Test
    void findTopByApplicationIdOrderByCreatedAtAsc_ShouldReturnEarliestMessage() {
        Optional<Message> result = messageRepository.findTopByApplicationIdOrderByCreatedAtAsc(application.getId());
        
        assertThat(result).isPresent();
        assertThat(result.get().getContent()).isEqualTo("First message");
    }

    @Test
    void markAsRead_ShouldMarkMessageAsRead() {
        messageRepository.markAsRead(message1.getId());
        entityManager.flush();
        entityManager.clear();
        
        Message updated = entityManager.find(Message.class, message1.getId());
        assertThat(updated.getIsRead()).isTrue();
    }

    @Test
    void markAllAsReadForReceiver_ShouldMarkAllUnreadMessagesAsRead() {
        messageRepository.markAllAsReadForReceiver(application.getId(), receiver.getId());
        entityManager.flush();
        entityManager.clear();
        
        long unreadCount = messageRepository.countByApplicationAndIsReadFalse(application);
        assertThat(unreadCount).isZero();
    }

    @Test
    void markAllAsReadByReceiver_ShouldMarkAllUnreadMessagesForReceiverAsRead() {
        messageRepository.markAllAsReadByReceiver(receiver.getId());
        entityManager.flush();
        entityManager.clear();
        
        long unreadCount = messageRepository.countByReceiverAndIsReadFalse(receiver);
        assertThat(unreadCount).isZero();
    }

    @Test
    void deleteByApplication_ShouldDeleteAllMessagesInApplication() {
        messageRepository.deleteByApplication(application);
        entityManager.flush();
        
        List<Message> remaining = messageRepository.findByApplicationId(application.getId());
        assertThat(remaining).isEmpty();
    }

    @Test
    void deleteAllMessagesByUserForGDPR_ShouldDeleteAllUserMessages() {
        messageRepository.deleteAllMessagesByUserForGDPR(sender.getId());
        entityManager.flush();
        
        long totalMessages = messageRepository.countAllMessages();
        assertThat(totalMessages).isZero();
    }

    @Test
    void anonymizeMessagesByUser_ShouldAnonymizeUserMessages() {
        messageRepository.anonymizeMessagesByUser(sender.getId());
        entityManager.flush();
        entityManager.clear();
        
        List<Message> messages = messageRepository.findByApplicationId(application.getId());
        boolean hasAnonymizedMessage = messages.stream()
            .anyMatch(m -> m.getContent().contains("[Message supprimé - utilisateur désactivé]"));
        assertThat(hasAnonymizedMessage).isTrue();
    }

    @Test
    void countAllMessages_ShouldReturnTotalMessageCount() {
        long count = messageRepository.countAllMessages();
        
        assertThat(count).isEqualTo(2);
    }

    @Test
    void countMessagesInPeriod_ShouldReturnMessageCountInPeriod() {
        LocalDateTime start = LocalDateTime.now().minusHours(3);
        LocalDateTime end = LocalDateTime.now();
        
        long count = messageRepository.countMessagesInPeriod(start, end);
        
        assertThat(count).isEqualTo(2);
    }

    @Test
    void findTopSenders_ShouldReturnTopSenders() {
        Pageable pageable = PageRequest.of(0, 10);
        
        List<Object[]> result = messageRepository.findTopSenders(pageable);
        
        assertThat(result).isNotEmpty();
        assertThat(result.get(0)).hasSize(3); // userId, email, count
    }

    @Test
    void findMostActiveConversations_ShouldReturnActiveConversations() {
        Pageable pageable = PageRequest.of(0, 10);
        
        List<Object[]> result = messageRepository.findMostActiveConversations(pageable);
        
        assertThat(result).isNotEmpty();
        assertThat(result.get(0)).hasSize(2); // applicationId, count
    }

    @Test
    void findByApplicationOrderByCreatedAtDesc_WithEmptyApplication_ShouldReturnEmptyPage() {
        Application emptyApplication = new Application();
        emptyApplication = entityManager.persistAndFlush(emptyApplication);
        Pageable pageable = PageRequest.of(0, 10);
        
        Page<Message> result = messageRepository.findByApplicationOrderByCreatedAtDesc(emptyApplication, pageable);
        
        assertThat(result.getContent()).isEmpty();
    }

    @Test
    void findByReceiverAndIsReadFalse_WithNoUnreadMessages_ShouldReturnEmptyList() {
        User userWithNoUnread = new User();
        userWithNoUnread.setEmail("nounread@test.com");
        userWithNoUnread = entityManager.persistAndFlush(userWithNoUnread);
        
        List<Message> result = messageRepository.findByReceiverAndIsReadFalse(userWithNoUnread);
        
        assertThat(result).isEmpty();
    }

    @Test
    void getConversationStats_WithNonExistentApplication_ShouldReturnEmpty() {
        Optional<ConversationStats> result = messageRepository.getConversationStats(999L);
        
        assertThat(result).isEmpty();
    }

    @Test
    void getUserMessageStats_WithNonExistentUser_ShouldReturnEmpty() {
        Optional<UserMessageStats> result = messageRepository.getUserMessageStats(999L);
        
        assertThat(result).isEmpty();
    }
}