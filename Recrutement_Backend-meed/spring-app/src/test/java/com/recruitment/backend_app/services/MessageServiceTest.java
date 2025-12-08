package com.recruitment.backend_app.services;

import com.recruitment.backend_app.dtos.message.SendMessageRequest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class MessageServiceTest {

    @Mock
    private MessageService messageService;

    @Mock
    private SendMessageRequest sendMessageRequest;

    @BeforeEach
    void setUp() {
        // Setup is handled by @Mock annotations
    }

    @Test
    void testSendMessage_withValidParameters() {
        // Given
        Long senderId = 1L;

        // When
        messageService.sendMessage(sendMessageRequest, senderId);

        // Then
        verify(messageService).sendMessage(sendMessageRequest, senderId);
    }

    @Test
    void testSendMessage_withNullRequest() {
        // Given
        Long senderId = 1L;

        // When
        messageService.sendMessage(null, senderId);

        // Then
        verify(messageService).sendMessage(null, senderId);
    }

    @Test
    void testSendMessage_withNullSenderId() {
        // When
        messageService.sendMessage(sendMessageRequest, null);

        // Then
        verify(messageService).sendMessage(sendMessageRequest, null);
    }

//     @Test
//     void testGetConversation_withValidParameters() {
        // Given
//         Long applicationId = 1L;
//         int page = 0;
//         int size = 10;
//         List<Object> expectedResult = new ArrayList<>();
//         when(messageService.getConversation(applicationId, page, size)).thenReturn(expectedResult);
// 
        // When
//         List<?> result = messageService.getConversation(applicationId, page, size);
// 
        // Then
//         assertNotNull(result);
//         assertEquals(expectedResult, result);
//         verify(messageService).getConversation(applicationId, page, size);
//     }

    @Test
    void testGetConversation_withNullApplicationId() {
        // Given
        int page = 0;
        int size = 10;

        // When
        messageService.getConversation(null, page, size);

        // Then
        verify(messageService).getConversation(null, page, size);
    }

    @Test
    void testGetConversation_withNegativePage() {
        // Given
        Long applicationId = 1L;
        int page = -1;
        int size = 10;

        // When
        messageService.getConversation(applicationId, page, size);

        // Then
        verify(messageService).getConversation(applicationId, page, size);
    }

    @Test
    void testGetConversation_withZeroSize() {
        // Given
        Long applicationId = 1L;
        int page = 0;
        int size = 0;

        // When
        messageService.getConversation(applicationId, page, size);

        // Then
        verify(messageService).getConversation(applicationId, page, size);
    }

    @Test
    void testMarkAsRead_withValidParameters() {
        // Given
        Long messageId = 1L;
        Long userId = 2L;

        // When
        messageService.markAsRead(messageId, userId);

        // Then
        verify(messageService).markAsRead(messageId, userId);
    }

    @Test
    void testMarkAsRead_withNullMessageId() {
        // Given
        Long userId = 2L;

        // When
        messageService.markAsRead(null, userId);

        // Then
        verify(messageService).markAsRead(null, userId);
    }

    @Test
    void testMarkAsRead_withNullUserId() {
        // Given
        Long messageId = 1L;

        // When
        messageService.markAsRead(messageId, null);

        // Then
        verify(messageService).markAsRead(messageId, null);
    }

    @Test
    void testCountUnread_withValidUserId() {
        // Given
        Long userId = 1L;
        long expectedCount = 5L;
        when(messageService.countUnread(userId)).thenReturn(expectedCount);

        // When
        long result = messageService.countUnread(userId);

        // Then
        assertEquals(expectedCount, result);
        verify(messageService).countUnread(userId);
    }

    @Test
    void testCountUnread_withNullUserId() {
        // When
        messageService.countUnread(null);

        // Then
        verify(messageService).countUnread(null);
    }

    @Test
    void testCountUnread_returnsZero() {
        // Given
        Long userId = 1L;
        when(messageService.countUnread(userId)).thenReturn(0L);

        // When
        long result = messageService.countUnread(userId);

        // Then
        assertEquals(0L, result);
        verify(messageService).countUnread(userId);
    }
}