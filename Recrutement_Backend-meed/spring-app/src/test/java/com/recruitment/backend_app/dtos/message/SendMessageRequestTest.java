package com.recruitment.backend_app.dtos.message;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SendMessageRequestTest {

    private SendMessageRequest sendMessageRequest;

    @BeforeEach
    void setUp() {
        sendMessageRequest = new SendMessageRequest();
    }

    @Test
    void testGetApplicationIdReturnsNull() {
        assertNull(sendMessageRequest.getApplicationId());
    }

    @Test
    void testSetApplicationIdWithValidValue() {
        Long applicationId = 123L;
        sendMessageRequest.setApplicationId(applicationId);
        assertEquals(applicationId, sendMessageRequest.getApplicationId());
    }

    @Test
    void testSetApplicationIdWithNull() {
        sendMessageRequest.setApplicationId(null);
        assertNull(sendMessageRequest.getApplicationId());
    }

    @Test
    void testGetReceiverIdReturnsNull() {
        assertNull(sendMessageRequest.getReceiverId());
    }

    @Test
    void testSetReceiverIdWithValidValue() {
        Long receiverId = 456L;
        sendMessageRequest.setReceiverId(receiverId);
        assertEquals(receiverId, sendMessageRequest.getReceiverId());
    }

    @Test
    void testSetReceiverIdWithNull() {
        sendMessageRequest.setReceiverId(null);
        assertNull(sendMessageRequest.getReceiverId());
    }

    @Test
    void testGetContentReturnsNull() {
        assertNull(sendMessageRequest.getContent());
    }

    @Test
    void testSetContentWithValidValue() {
        String content = "Test message content";
        sendMessageRequest.setContent(content);
        assertEquals(content, sendMessageRequest.getContent());
    }

    @Test
    void testSetContentWithNull() {
        sendMessageRequest.setContent(null);
        assertNull(sendMessageRequest.getContent());
    }

    @Test
    void testSetContentWithEmptyString() {
        String content = "";
        sendMessageRequest.setContent(content);
        assertEquals(content, sendMessageRequest.getContent());
    }

    @Test
    void testAllFieldsSetAndGet() {
        Long applicationId = 789L;
        Long receiverId = 101L;
        String content = "Complete message";

        sendMessageRequest.setApplicationId(applicationId);
        sendMessageRequest.setReceiverId(receiverId);
        sendMessageRequest.setContent(content);

        assertEquals(applicationId, sendMessageRequest.getApplicationId());
        assertEquals(receiverId, sendMessageRequest.getReceiverId());
        assertEquals(content, sendMessageRequest.getContent());
    }
}