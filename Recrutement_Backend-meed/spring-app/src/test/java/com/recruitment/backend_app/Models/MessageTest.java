package com.recruitment.backend_app.Models;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class MessageTest {

    @Mock
    private Application mockApplication;

    @Mock
    private User mockSender;

    @Mock
    private User mockReceiver;

    private Message message;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        message = new Message();
    }

    @Test
    @DisplayName("Should create message with no-args constructor")
    void testNoArgsConstructor() {
        Message newMessage = new Message();
        
        assertNull(newMessage.getId());
        assertNull(newMessage.getApplication());
        assertNull(newMessage.getSender());
        assertNull(newMessage.getReceiver());
        assertNull(newMessage.getContent());
        assertEquals(Message.MessageType.TEXT, newMessage.getType());
        assertFalse(newMessage.getIsRead());
        assertNull(newMessage.getCreatedAt());
    }

    @Test
    @DisplayName("Should create message with parameterized constructor")
    void testParameterizedConstructor() {
        String content = "Test message content";
        
        Message newMessage = new Message(mockApplication, mockSender, mockReceiver, content);
        
        assertEquals(mockApplication, newMessage.getApplication());
        assertEquals(mockSender, newMessage.getSender());
        assertEquals(mockReceiver, newMessage.getReceiver());
        assertEquals(content, newMessage.getContent());
        assertEquals(Message.MessageType.TEXT, newMessage.getType());
        assertFalse(newMessage.getIsRead());
    }

    @Test
    @DisplayName("Should set default values when both isRead and type are null")
    void testPrePersistWithBothNull() {
        message.setIsRead(null);
        message.setType(null);
        
        message.prePersist();
        
        assertFalse(message.getIsRead());
        assertEquals(Message.MessageType.TEXT, message.getType());
    }

    @Test
    @DisplayName("Should set default isRead when only isRead is null")
    void testPrePersistWithIsReadNull() {
        message.setIsRead(null);
        message.setType(Message.MessageType.FILE);
        
        message.prePersist();
        
        assertFalse(message.getIsRead());
        assertEquals(Message.MessageType.FILE, message.getType());
    }

    @Test
    @DisplayName("Should set default type when only type is null")
    void testPrePersistWithTypeNull() {
        message.setIsRead(true);
        message.setType(null);
        
        message.prePersist();
        
        assertTrue(message.getIsRead());
        assertEquals(Message.MessageType.TEXT, message.getType());
    }

    @Test
    @DisplayName("Should not change values when both are not null")
    void testPrePersistWithNonNullValues() {
        message.setIsRead(true);
        message.setType(Message.MessageType.SYSTEM);
        
        message.prePersist();
        
        assertTrue(message.getIsRead());
        assertEquals(Message.MessageType.SYSTEM, message.getType());
    }

    @Test
    @DisplayName("Should test all MessageType enum values")
    void testMessageTypeEnum() {
        assertEquals(3, Message.MessageType.values().length);
        assertEquals(Message.MessageType.TEXT, Message.MessageType.valueOf("TEXT"));
        assertEquals(Message.MessageType.FILE, Message.MessageType.valueOf("FILE"));
        assertEquals(Message.MessageType.SYSTEM, Message.MessageType.valueOf("SYSTEM"));
    }

    @Test
    @DisplayName("Should test setter and getter methods")
    void testSettersAndGetters() {
        Long id = 1L;
        String content = "Test content";
        LocalDateTime now = LocalDateTime.now();
        
        message.setId(id);
        message.setApplication(mockApplication);
        message.setSender(mockSender);
        message.setReceiver(mockReceiver);
        message.setContent(content);
        message.setType(Message.MessageType.FILE);
        message.setIsRead(true);
        message.setCreatedAt(now);
        
        assertEquals(id, message.getId());
        assertEquals(mockApplication, message.getApplication());
        assertEquals(mockSender, message.getSender());
        assertEquals(mockReceiver, message.getReceiver());
        assertEquals(content, message.getContent());
        assertEquals(Message.MessageType.FILE, message.getType());
        assertTrue(message.getIsRead());
        assertEquals(now, message.getCreatedAt());
    }

    @Test
    @DisplayName("Should test equals method with same id")
    void testEqualsWithSameId() {
        Message message1 = new Message();
        Message message2 = new Message();
        
        message1.setId(1L);
        message2.setId(1L);
        
        assertEquals(message1, message2);
        assertEquals(message1.hashCode(), message2.hashCode());
    }

    @Test
    @DisplayName("Should test equals method with different id")
    void testEqualsWithDifferentId() {
        Message message1 = new Message();
        Message message2 = new Message();
        
        message1.setId(1L);
        message2.setId(2L);
        
        assertNotEquals(message1, message2);
    }

    @Test
    @DisplayName("Should test equals method with null id")
    void testEqualsWithNullId() {
        Message message1 = new Message();
        Message message2 = new Message();
        
        assertEquals(message1, message2);
        assertEquals(message1.hashCode(), message2.hashCode());
    }

    @Test
    @DisplayName("Should test equals method with null object")
    void testEqualsWithNull() {
        Message message1 = new Message();
        message1.setId(1L);
        
        assertNotEquals(message1, null);
    }

    @Test
    @DisplayName("Should test equals method with different class")
    void testEqualsWithDifferentClass() {
        Message message1 = new Message();
        message1.setId(1L);
        String notAMessage = "Not a message";
        
        assertNotEquals(message1, notAMessage);
    }

    @Test
    @DisplayName("Should test toString method")
    void testToString() {
        message.setId(1L);
        message.setContent("Test content");
        
        String toString = message.toString();
        
        assertNotNull(toString);
        assertTrue(toString.contains("Message"));
    }
}