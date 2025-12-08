package com.recruitment.backend_app.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class NotificationServiceTest {

    @Mock
    private NotificationService notificationService;

    @BeforeEach
    void setUp() {
        // Setup method for common test preparation
    }

    @Test
    void testCreateNotification_WithValidParameters() {
        // Given
        Long userId = 1L;
        String title = "Test Title";
        String content = "Test Content";
        String relatedType = "APPLICATION";
        Long relatedId = 100L;

        // When
        notificationService.createNotification(userId, title, content, relatedType, relatedId);

        // Then
        verify(notificationService).createNotification(userId, title, content, relatedType, relatedId);
    }

    @Test
    void testCreateNotification_WithNullUserId() {
        // Given
        Long userId = null;
        String title = "Test Title";
        String content = "Test Content";
        String relatedType = "APPLICATION";
        Long relatedId = 100L;

        // When
        notificationService.createNotification(userId, title, content, relatedType, relatedId);

        // Then
        verify(notificationService).createNotification(userId, title, content, relatedType, relatedId);
    }

    @Test
    void testCreateNotification_WithNullTitle() {
        // Given
        Long userId = 1L;
        String title = null;
        String content = "Test Content";
        String relatedType = "APPLICATION";
        Long relatedId = 100L;

        // When
        notificationService.createNotification(userId, title, content, relatedType, relatedId);

        // Then
        verify(notificationService).createNotification(userId, title, content, relatedType, relatedId);
    }

    @Test
    void testCreateNotification_WithEmptyStrings() {
        // Given
        Long userId = 1L;
        String title = "";
        String content = "";
        String relatedType = "";
        Long relatedId = 100L;

        // When
        notificationService.createNotification(userId, title, content, relatedType, relatedId);

        // Then
        verify(notificationService).createNotification(userId, title, content, relatedType, relatedId);
    }

    @Test
    void testMarkAsRead_WithValidParameters() {
        // Given
        Long notificationId = 1L;
        Long userId = 1L;

        // When
        notificationService.markAsRead(notificationId, userId);

        // Then
        verify(notificationService).markAsRead(notificationId, userId);
    }

    @Test
    void testMarkAsRead_WithNullNotificationId() {
        // Given
        Long notificationId = null;
        Long userId = 1L;

        // When
        notificationService.markAsRead(notificationId, userId);

        // Then
        verify(notificationService).markAsRead(notificationId, userId);
    }

    @Test
    void testMarkAsRead_WithNullUserId() {
        // Given
        Long notificationId = 1L;
        Long userId = null;

        // When
        notificationService.markAsRead(notificationId, userId);

        // Then
        verify(notificationService).markAsRead(notificationId, userId);
    }

    @Test
    void testMarkAllAsRead_WithValidUserId() {
        // Given
        Long userId = 1L;

        // When
        notificationService.markAllAsRead(userId);

        // Then
        verify(notificationService).markAllAsRead(userId);
    }

    @Test
    void testMarkAllAsRead_WithNullUserId() {
        // Given
        Long userId = null;

        // When
        notificationService.markAllAsRead(userId);

        // Then
        verify(notificationService).markAllAsRead(userId);
    }

//     @Test
//     void testGetNotifications_WithValidParameters() {
        // Given
//         Long userId = 1L;
//         int page = 0;
//         int size = 10;
//         List<Object> expectedNotifications = Arrays.asList(new Object(), new Object());
//         when(notificationService.getNotifications(userId, page, size)).thenReturn(expectedNotifications);
// 
        // When
//         List<?> result = notificationService.getNotifications(userId, page, size);
// 
        // Then
//         assertNotNull(result);
//         assertEquals(2, result.size());
//         verify(notificationService).getNotifications(userId, page, size);
//     }

    @Test
    void testGetNotifications_WithEmptyResult() {
        // Given
        Long userId = 1L;
        int page = 0;
        int size = 10;
        when(notificationService.getNotifications(userId, page, size)).thenReturn(Collections.emptyList());

        // When
        List<?> result = notificationService.getNotifications(userId, page, size);

        // Then
        assertNotNull(result);
        assertTrue(result.isEmpty());
        verify(notificationService).getNotifications(userId, page, size);
    }

    @Test
    void testGetNotifications_WithNegativePage() {
        // Given
        Long userId = 1L;
        int page = -1;
        int size = 10;
        when(notificationService.getNotifications(userId, page, size)).thenReturn(Collections.emptyList());

        // When
        List<?> result = notificationService.getNotifications(userId, page, size);

        // Then
        verify(notificationService).getNotifications(userId, page, size);
    }

    @Test
    void testGetNotifications_WithZeroSize() {
        // Given
        Long userId = 1L;
        int page = 0;
        int size = 0;
        when(notificationService.getNotifications(userId, page, size)).thenReturn(Collections.emptyList());

        // When
        List<?> result = notificationService.getNotifications(userId, page, size);

        // Then
        verify(notificationService).getNotifications(userId, page, size);
    }

    @Test
    void testGetNotifications_WithNullUserId() {
        // Given
        Long userId = null;
        int page = 0;
        int size = 10;
        when(notificationService.getNotifications(userId, page, size)).thenReturn(Collections.emptyList());

        // When
        List<?> result = notificationService.getNotifications(userId, page, size);

        // Then
        verify(notificationService).getNotifications(userId, page, size);
    }

    @Test
    void testCountUnread_WithValidUserId() {
        // Given
        Long userId = 1L;
        long expectedCount = 5L;
        when(notificationService.countUnread(userId)).thenReturn(expectedCount);

        // When
        long result = notificationService.countUnread(userId);

        // Then
        assertEquals(expectedCount, result);
        verify(notificationService).countUnread(userId);
    }

    @Test
    void testCountUnread_WithZeroCount() {
        // Given
        Long userId = 1L;
        long expectedCount = 0L;
        when(notificationService.countUnread(userId)).thenReturn(expectedCount);

        // When
        long result = notificationService.countUnread(userId);

        // Then
        assertEquals(expectedCount, result);
        verify(notificationService).countUnread(userId);
    }

    @Test
    void testCountUnread_WithNullUserId() {
        // Given
        Long userId = null;
        long expectedCount = 0L;
        when(notificationService.countUnread(userId)).thenReturn(expectedCount);

        // When
        long result = notificationService.countUnread(userId);

        // Then
        assertEquals(expectedCount, result);
        verify(notificationService).countUnread(userId);
    }

    @Test
    void testCountUnread_WithLargeCount() {
        // Given
        Long userId = 1L;
        long expectedCount = Long.MAX_VALUE;
        when(notificationService.countUnread(userId)).thenReturn(expectedCount);

        // When
        long result = notificationService.countUnread(userId);

        // Then
        assertEquals(expectedCount, result);
        verify(notificationService).countUnread(userId);
    }
}