package com.recruitment.repository;

import com.recruitment.backend_app.Models.Application;
import com.recruitment.backend_app.Models.Message;
import com.recruitment.backend_app.Models.Message.MessageType;
import com.recruitment.backend_app.Models.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface MessageRepository extends JpaRepository<Message, Long> {
    
    // ========== PROJECTIONS (inline records) ==========
    
    record MessageSummary(
        Long id,
        String content,
        String senderEmail,
        String receiverEmail,
        Boolean isRead,
        LocalDateTime createdAt
    ) {}
    
    record ConversationStats(
        Long applicationId,
        Long totalMessages,
        Long unreadMessages
    ) {}
    
    record UserMessageStats(
        Long userId,
        String userEmail,
        Long totalSent,
        Long totalReceived,
        Long unreadCount
    ) {}
    
    // ========== BASIC QUERIES ==========
    
    // Messages d'une candidature (paginé, ordre décroissant)
    Page<Message> findByApplicationOrderByCreatedAtDesc(
        Application application, 
        Pageable pageable
    );
    
    // Messages d'une candidature (liste complète, ordre croissant pour chat)
    List<Message> findByApplicationOrderByCreatedAtAsc(Application application);
    
    // Messages d'une candidature par ID
    @Query("""
        SELECT m FROM Message m
        WHERE m.application.id = :applicationId
        ORDER BY m.createdAt ASC
    """)
    List<Message> findByApplicationId(@Param("applicationId") Long applicationId);
    
    // ========== UNREAD MESSAGES ==========
    
    // Messages non lus d'un utilisateur
    List<Message> findByReceiverAndIsReadFalse(User receiver);
    
    // Compter messages non lus d'un utilisateur
    long countByReceiverAndIsReadFalse(User receiver);
    
    // Messages non lus d'une candidature
    List<Message> findByApplicationAndIsReadFalseOrderByCreatedAtDesc(Application application);
    
    // Compter messages non lus d'une candidature
    long countByApplicationAndIsReadFalse(Application application);
    
    // Messages non lus d'un receiver pour une application spécifique
    @Query("""
        SELECT m FROM Message m
        WHERE m.application.id = :applicationId
        AND m.receiver.id = :receiverId
        AND m.isRead = false
        ORDER BY m.createdAt ASC
    """)
    List<Message> findUnreadByApplicationAndReceiver(
        @Param("applicationId") Long applicationId,
        @Param("receiverId") Long receiverId
    );
    
    // ========== CONVERSATION QUERIES ==========
    
    // Messages entre deux utilisateurs (toutes candidatures)
    @Query("""
        SELECT m FROM Message m
        WHERE (m.sender.id = :user1Id AND m.receiver.id = :user2Id)
        OR (m.sender.id = :user2Id AND m.receiver.id = :user1Id)
        ORDER BY m.createdAt DESC
    """)
    Page<Message> findConversationBetweenUsers(
        @Param("user1Id") Long user1Id,
        @Param("user2Id") Long user2Id,
        Pageable pageable
    );
    
    // Messages envoyés ou reçus par un utilisateur
    Page<Message> findBySenderOrReceiverOrderByCreatedAtDesc(
        User sender, 
        User receiver, 
        Pageable pageable
    );
    
    // Toutes les conversations d'un utilisateur (groupées par application)
    @Query("""
        SELECT DISTINCT m.application FROM Message m
        WHERE m.sender.id = :userId OR m.receiver.id = :userId
        ORDER BY m.createdAt DESC
    """)
    List<Application> findDistinctApplicationsByUser(@Param("userId") Long userId);
    
    // ========== SEARCH & FILTER ==========
    
    // Recherche dans le contenu des messages
    @Query("""
        SELECT m FROM Message m
        WHERE m.application.id = :applicationId
        AND LOWER(m.content) LIKE LOWER(CONCAT('%', :keyword, '%'))
        ORDER BY m.createdAt DESC
    """)
    List<Message> searchInConversation(
        @Param("applicationId") Long applicationId,
        @Param("keyword") String keyword
    );
    
    // Messages par type
    List<Message> findByApplicationAndTypeOrderByCreatedAtAsc(
        Application application, 
        MessageType type
    );
    
    // Messages dans une période
    @Query("""
        SELECT m FROM Message m
        WHERE m.application.id = :applicationId
        AND m.createdAt BETWEEN :startDate AND :endDate
        ORDER BY m.createdAt ASC
    """)
    List<Message> findByApplicationAndDateRange(
        @Param("applicationId") Long applicationId,
        @Param("startDate") LocalDateTime startDate,
        @Param("endDate") LocalDateTime endDate
    );
    
    // ========== STATISTICS ==========
    
    // Statistiques d'une conversation
    @Query("""
        SELECT new com.recruitment.repository.MessageRepository$ConversationStats(
            m.application.id,
            COUNT(m),
            SUM(CASE WHEN m.isRead = false THEN 1 ELSE 0 END)
        )
        FROM Message m
        WHERE m.application.id = :applicationId
        GROUP BY m.application.id
    """)
    Optional<ConversationStats> getConversationStats(@Param("applicationId") Long applicationId);
    
    // Statistiques d'un utilisateur
    @Query("""
        SELECT new com.recruitment.repository.MessageRepository$UserMessageStats(
            :userId,
            u.email,
            (SELECT COUNT(m1) FROM Message m1 WHERE m1.sender.id = :userId),
            (SELECT COUNT(m2) FROM Message m2 WHERE m2.receiver.id = :userId),
            (SELECT COUNT(m3) FROM Message m3 WHERE m3.receiver.id = :userId AND m3.isRead = false)
        )
        FROM User u
        WHERE u.id = :userId
    """)
    Optional<UserMessageStats> getUserMessageStats(@Param("userId") Long userId);
    
    // Nombre total de messages par application
    long countByApplication(Application application);
    
    // Nombre de messages envoyés par un utilisateur
    long countBySender(User sender);
    
    // Nombre de messages reçus par un utilisateur
    long countByReceiver(User receiver);
    
    // ========== PROJECTIONS OPTIMISÉES ==========
    
    // Résumé des messages (pour listes)
    @Query("""
        SELECT new com.recruitment.repository.MessageRepository$MessageSummary(
            m.id, m.content, m.sender.email, m.receiver.email, m.isRead, m.createdAt
        )
        FROM Message m
        WHERE m.application.id = :applicationId
        ORDER BY m.createdAt DESC
    """)
    List<MessageSummary> findMessageSummariesByApplication(
        @Param("applicationId") Long applicationId
    );
    
    // ✅ CORRIGÉ : Dernier message d'une conversation (sans LIMIT 1)
    Optional<Message> findTopByApplicationIdOrderByCreatedAtDesc(Long applicationId);
    
    // ✅ BONUS : Dernier message d'une conversation avec Application entity
    Optional<Message> findTopByApplicationOrderByCreatedAtDesc(Application application);
    
    // Premier message d'une conversation
    Optional<Message> findTopByApplicationIdOrderByCreatedAtAsc(Long applicationId);
    
    // ========== UPDATES ==========
    
    // Marquer un message comme lu
    @Modifying
    @Query("UPDATE Message m SET m.isRead = true WHERE m.id = :messageId")
    void markAsRead(@Param("messageId") Long messageId);
    
    // Marquer tous les messages d'une conversation comme lus pour un receiver
    @Modifying
    @Query("""
        UPDATE Message m SET m.isRead = true 
        WHERE m.application.id = :applicationId 
        AND m.receiver.id = :receiverId 
        AND m.isRead = false
    """)
    void markAllAsReadForReceiver(
        @Param("applicationId") Long applicationId,
        @Param("receiverId") Long receiverId
    );
    
    // Marquer tous les messages non lus d'un receiver
    @Modifying
    @Query("UPDATE Message m SET m.isRead = true WHERE m.receiver.id = :receiverId AND m.isRead = false")
    void markAllAsReadByReceiver(@Param("receiverId") Long receiverId);
    
    // ========== DELETE ==========
    
    // Supprimer tous les messages d'une candidature
    void deleteByApplication(Application application);
    
    // ✅ GDPR COMPLIANCE : Supprimer tous les messages d'un utilisateur
    // ⚠️ ATTENTION : Supprime TOUS les messages où l'utilisateur est sender OU receiver
    // Utiliser UNIQUEMENT pour conformité RGPD (suppression complète du compte)
    @Modifying
    @Query("DELETE FROM Message m WHERE m.sender.id = :userId OR m.receiver.id = :userId")
    void deleteAllMessagesByUserForGDPR(@Param("userId") Long userId);
    
    // Alternative : Anonymiser au lieu de supprimer (meilleure pratique)
    @Modifying
    @Query("""
        UPDATE Message m 
        SET m.content = '[Message supprimé - utilisateur désactivé]'
        WHERE m.sender.id = :userId OR m.receiver.id = :userId
    """)
    void anonymizeMessagesByUser(@Param("userId") Long userId);
    
    // ========== ADMIN QUERIES ==========
    
    // Total messages dans le système
    @Query("SELECT COUNT(m) FROM Message m")
    long countAllMessages();
    
    // Messages créés dans une période (admin stats)
    @Query("""
        SELECT COUNT(m) FROM Message m 
        WHERE m.createdAt BETWEEN :startDate AND :endDate
    """)
    long countMessagesInPeriod(
        @Param("startDate") LocalDateTime startDate,
        @Param("endDate") LocalDateTime endDate
    );
    
    // Utilisateurs les plus actifs (top senders)
    @Query("""
        SELECT m.sender.id, m.sender.email, COUNT(m)
        FROM Message m
        GROUP BY m.sender.id, m.sender.email
        ORDER BY COUNT(m) DESC
    """)
    List<Object[]> findTopSenders(Pageable pageable);
    
    // Conversations les plus actives
    @Query("""
        SELECT m.application.id, COUNT(m)
        FROM Message m
        GROUP BY m.application.id
        ORDER BY COUNT(m) DESC
    """)
    List<Object[]> findMostActiveConversations(Pageable pageable);
}