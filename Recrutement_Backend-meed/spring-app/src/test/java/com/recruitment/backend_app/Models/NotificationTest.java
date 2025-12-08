package com.recruitment.backend_app.Models;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDateTime;

class NotificationTest {

    private Notification notification;
    private User user;

    @BeforeEach
    void setUp() {
        notification = new Notification();
        user = new User();
    }

    @Test
    void testDefaultConstructor() {
        Notification newNotification = new Notification();
        
        assertThat(newNotification.getId()).isNull();
        assertThat(newNotification.getUser()).isNull();
        assertThat(newNotification.getTitle()).isNull();
        assertThat(newNotification.getMessage()).isNull();
        assertThat(newNotification.getLink()).isNull();
        assertThat(newNotification.getType()).isEqualTo(Notification.NotificationType.GENERAL);
        assertThat(newNotification.getIsRead()).isFalse();
        assertThat(newNotification.getCreatedAt()).isNull();
        assertThat(newNotification.getUpdatedAt()).isNull();
    }

    @Test
    void testSetAndGetId() {
        Long id = 1L;
        notification.setId(id);
        
        assertThat(notification.getId()).isEqualTo(id);
    }

    @Test
    void testSetAndGetUser() {
        notification.setUser(user);
        
        assertThat(notification.getUser()).isEqualTo(user);
    }

    @Test
    void testSetAndGetTitle() {
        String title = "Test Title";
        notification.setTitle(title);
        
        assertThat(notification.getTitle()).isEqualTo(title);
    }

    @Test
    void testSetAndGetMessage() {
        String message = "Test Message";
        notification.setMessage(message);
        
        assertThat(notification.getMessage()).isEqualTo(message);
    }

    @Test
    void testSetAndGetLink() {
        String link = "https://example.com";
        notification.setLink(link);
        
        assertThat(notification.getLink()).isEqualTo(link);
    }

    @Test
    void testSetAndGetType() {
        notification.setType(Notification.NotificationType.INTERVIEW_REMINDER);
        
        assertThat(notification.getType()).isEqualTo(Notification.NotificationType.INTERVIEW_REMINDER);
    }

    @Test
    void testSetAndGetIsRead() {
        notification.setIsRead(true);
        
        assertThat(notification.getIsRead()).isTrue();
        
        notification.setIsRead(false);
        
        assertThat(notification.getIsRead()).isFalse();
    }

    @Test
    void testSetAndGetCreatedAt() {
        LocalDateTime now = LocalDateTime.now();
        notification.setCreatedAt(now);
        
        assertThat(notification.getCreatedAt()).isEqualTo(now);
    }

    @Test
    void testSetAndGetUpdatedAt() {
        LocalDateTime now = LocalDateTime.now();
        notification.setUpdatedAt(now);
        
        assertThat(notification.getUpdatedAt()).isEqualTo(now);
    }

    @Test
    void testEqualsWithSameId() {
        notification.setId(1L);
        Notification other = new Notification();
        other.setId(1L);
        
        assertThat(notification).isEqualTo(other);
    }

    @Test
    void testEqualsWithDifferentId() {
        notification.setId(1L);
        Notification other = new Notification();
        other.setId(2L);
        
        assertThat(notification).isNotEqualTo(other);
    }

    @Test
    void testEqualsWithNullId() {
        notification.setId(null);
        Notification other = new Notification();
        other.setId(null);
        
        assertThat(notification).isEqualTo(other);
    }

    @Test
    void testEqualsWithOneNullId() {
        notification.setId(1L);
        Notification other = new Notification();
        other.setId(null);
        
        assertThat(notification).isNotEqualTo(other);
    }

    @Test
    void testEqualsWithNull() {
        assertThat(notification).isNotEqualTo(null);
    }

    @Test
    void testEqualsWithDifferentClass() {
        assertThat(notification).isNotEqualTo("not a notification");
    }

    @Test
    void testHashCodeConsistency() {
        notification.setId(1L);
        int hashCode1 = notification.hashCode();
        int hashCode2 = notification.hashCode();
        
        assertThat(hashCode1).isEqualTo(hashCode2);
    }

    @Test
    void testHashCodeWithSameId() {
        notification.setId(1L);
        Notification other = new Notification();
        other.setId(1L);
        
        assertThat(notification.hashCode()).isEqualTo(other.hashCode());
    }

    @Test
    void testHashCodeWithDifferentId() {
        notification.setId(1L);
        Notification other = new Notification();
        other.setId(2L);
        
        assertThat(notification.hashCode()).isNotEqualTo(other.hashCode());
    }

    @Test
    void testHashCodeWithNullId() {
        notification.setId(null);
        
        assertDoesNotThrow(() -> notification.hashCode());
    }

    @Test
    void testNotificationTypeEnum() {
        assertThat(Notification.NotificationType.values()).hasSize(4);
        assertThat(Notification.NotificationType.valueOf("GENERAL")).isEqualTo(Notification.NotificationType.GENERAL);
        assertThat(Notification.NotificationType.valueOf("INTERVIEW_REMINDER")).isEqualTo(Notification.NotificationType.INTERVIEW_REMINDER);
        assertThat(Notification.NotificationType.valueOf("APPLICATION_UPDATE")).isEqualTo(Notification.NotificationType.APPLICATION_UPDATE);
        assertThat(Notification.NotificationType.valueOf("SYSTEM")).isEqualTo(Notification.NotificationType.SYSTEM);
    }

    @Test
    void testToString() {
        notification.setId(1L);
        notification.setTitle("Test");
        
        String toString = notification.toString();
        
        assertThat(toString).contains("id=1");
        assertThat(toString).contains("title=Test");
    }
}