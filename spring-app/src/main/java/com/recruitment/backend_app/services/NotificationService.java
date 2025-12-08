package com.recruitment.backend_app.services;

import com.recruitment.backend_app.dtos.application.ApplicationResponse;
import java.util.List;

public interface NotificationService {
    void createNotification(Long userId, String title, String content, String relatedType, Long relatedId);
    void markAsRead(Long notificationId, Long userId);
    void markAllAsRead(Long userId);
    List<?> getNotifications(Long userId, int page, int size);
    long countUnread(Long userId);
}
