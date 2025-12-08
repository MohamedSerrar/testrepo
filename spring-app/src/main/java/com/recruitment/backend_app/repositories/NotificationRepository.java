package com.recruitment.repository;

import com.recruitment.backend_app.Models.Notification;
import com.recruitment.backend_app.Models.Notification.NotificationType;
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

@Repository
public interface NotificationRepository extends JpaRepository<Notification, Long> {
    
    // ========== PROJECTIONS (inline records) ==========
    
    record NotificationSummary(
        Long id,
        NotificationType type,
        String title,
        Boolean isRead,
        LocalDateTime createdAt
    ) {}
    
    record UserNotificationStats(
        Long userId,
        Long totalNotifications,
        Long unreadCount,
        Long readCount
    ) {}
    
    record NotificationTypeStats(
        NotificationType type,
        Long count
    ) {}
    
    // ========== BASIC QUERIES ==========
    
    // Notifications d'un utilisateur (paginé)
    Page<Notification> findByUserOrderByCreatedAtDesc(User user, Pageable pageable);
    
    // Notifications d'un utilisateur par ID
    @Query("""
        SELECT n FROM Notification n
        WHERE n.user.id = :userId
        ORDER BY n.createdAt DESC
    """)
    Page<Notification> findByUserId(@Param("userId") Long userId, Pageable pageable);
    
    // ========== UNREAD NOTIFICATIONS ==========
    
    // Notifications non lues d'un utilisateur
    List<Notification> findByUserAndIsReadFalseOrderByCreatedAtDesc(User user);
    
    // Compter notifications non lues
    long countByUserAndIsReadFalse(User user);
    
    // Notifications non lues par ID utilisateur
    @Query("""
        SELECT n FROM Notification n
        WHERE n.user.id = :userId
        AND n.isRead = false
        ORDER BY n.createdAt DESC
    """)
    List<Notification> findUnreadByUserId(@Param("userId") Long userId);
    
    // ========== QUERIES PAR TYPE ==========
    
    // ⚠️ CORRIGÉ : type est un ENUM, pas String
    Page<Notification> findByTypeOrderByCreatedAtDesc(
        NotificationType type, 
        Pageable pageable
    );
    
    List<Notification> findByUserAndType(User user, NotificationType type);
    
    // Notifications d'un type spécifique non lues
    List<Notification> findByUserAndTypeAndIsReadFalse(
        User user, 
        NotificationType type
    );
    
    // ========== QUERIES PAR PÉRIODE ==========
    
    // Notifications dans une période
    @Query("""
        SELECT n FROM Notification n
        WHERE n.user.id = :userId
        AND n.createdAt BETWEEN :startDate AND :endDate
        ORDER BY n.createdAt DESC
    """)
    List<Notification> findByUserAndDateRange(
        @Param("userId") Long userId,
        @Param("startDate") LocalDateTime startDate,
        @Param("endDate") LocalDateTime endDate
    );
    
    // Notifications récentes (dernières 24h)
    @Query("""
        SELECT n FROM Notification n
        WHERE n.user.id = :userId
        AND n.createdAt >= :since
        ORDER BY n.createdAt DESC
    """)
    List<Notification> findRecentByUser(
        @Param("userId") Long userId,
        @Param("since") LocalDateTime since
    );
    
    // ========== QUERIES PAR ENTITÉ LIÉE ==========
    
    // Notifications liées à une entité spécifique
    @Query("""
        SELECT n FROM Notification n
        WHERE n.user.id = :userId
        AND n.relatedId = :relatedId
        AND n.relatedType = :relatedType
        ORDER BY n.createdAt DESC
    """)
    List<Notification> findByUserAndRelatedEntity(
        @Param("userId") Long userId,
        @Param("relatedId") Long relatedId,
        @Param("relatedType") String relatedType
    );
    
    // ========== PROJECTIONS OPTIMISÉES ==========
    
    // Résumé des notifications (léger)
    @Query("""
        SELECT new com.recruitment.repository.NotificationRepository$NotificationSummary(
            n.id, n.type, n.title, n.isRead, n.createdAt
        )
        FROM Notification n
        WHERE n.user.id = :userId
        ORDER BY n.createdAt DESC
    """)
    List<NotificationSummary> findNotificationSummariesByUser(@Param("userId") Long userId);
    
    // ========== STATISTICS ==========
    
    // Statistiques d'un utilisateur
    @Query("""
        SELECT new com.recruitment.repository.NotificationRepository$UserNotificationStats(
            :userId,
            COUNT(n),
            SUM(CASE WHEN n.isRead = false THEN 1 ELSE 0 END),
            SUM(CASE WHEN n.isRead = true THEN 1 ELSE 0 END)
        )
        FROM Notification n
        WHERE n.user.id = :userId
        GROUP BY n.user.id
    """)
    UserNotificationStats getUserNotificationStats(@Param("userId") Long userId);
    
    // Statistiques par type
    @Query("""
        SELECT new com.recruitment.repository.NotificationRepository$NotificationTypeStats(
            n.type, COUNT(n)
        )
        FROM Notification n
        GROUP BY n.type
        ORDER BY COUNT(n) DESC
    """)
    List<NotificationTypeStats> getNotificationsByType();
    
    // Statistiques par type pour un utilisateur
    @Query("""
        SELECT new com.recruitment.repository.NotificationRepository$NotificationTypeStats(
            n.type, COUNT(n)
        )
        FROM Notification n
        WHERE n.user.id = :userId
        GROUP BY n.type
        ORDER BY COUNT(n) DESC
    """)
    List<NotificationTypeStats> getNotificationsByTypeForUser(@Param("userId") Long userId);
    
    // ========== UPDATES ==========
    
    // Marquer une notification comme lue
    @Modifying
    @Query("UPDATE Notification n SET n.isRead = true WHERE n.id = :id")
    void markAsRead(@Param("id") Long id);
    
    // Marquer toutes les notifications d'un utilisateur comme lues
    @Modifying
    @Query("UPDATE Notification n SET n.isRead = true WHERE n.user.id = :userId AND n.isRead = false")
    void markAllAsReadByUser(@Param("userId") Long userId);
    
    // Marquer les notifications d'un type comme lues
    @Modifying
    @Query("""
        UPDATE Notification n SET n.isRead = true 
        WHERE n.user.id = :userId 
        AND n.type = :type 
        AND n.isRead = false
    """)
    void markAsReadByType(
        @Param("userId") Long userId,
        @Param("type") NotificationType type
    );
    
    // ========== DELETE ==========
    
    // Supprimer les notifications lues d'un utilisateur
    @Modifying
    @Query("DELETE FROM Notification n WHERE n.user.id = :userId AND n.isRead = true")
    void deleteReadNotificationsByUser(@Param("userId") Long userId);
    
    // Supprimer les anciennes notifications (cleanup)
    @Modifying
    @Query("DELETE FROM Notification n WHERE n.createdAt < :beforeDate")
    void deleteOlderThan(@Param("beforeDate") LocalDateTime beforeDate);
    
    // Supprimer toutes les notifications d'un utilisateur (GDPR)
    @Modifying
    @Query("DELETE FROM Notification n WHERE n.user.id = :userId")
    void deleteAllByUserForGDPR(@Param("userId") Long userId);
    
    // ========== ADMIN QUERIES ==========
    
    // Total notifications
    @Query("SELECT COUNT(n) FROM Notification n")
    long countAllNotifications();
    
    // Notifications dans une période (admin)
    @Query("""
        SELECT COUNT(n) FROM Notification n
        WHERE n.createdAt BETWEEN :startDate AND :endDate
    """)
    long countNotificationsInPeriod(
        @Param("startDate") LocalDateTime startDate,
        @Param("endDate") LocalDateTime endDate
    );
    
    // Utilisateurs avec le plus de notifications non lues
    @Query("""
        SELECT n.user.id, n.user.email, COUNT(n)
        FROM Notification n
        WHERE n.isRead = false
        GROUP BY n.user.id, n.user.email
        ORDER BY COUNT(n) DESC
    """)
    List<Object[]> findUsersWithMostUnreadNotifications(Pageable pageable);
}
