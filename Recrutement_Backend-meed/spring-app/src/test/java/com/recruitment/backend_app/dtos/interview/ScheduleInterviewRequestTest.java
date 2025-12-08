package com.recruitment.backend_app.dtos.interview;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class ScheduleInterviewRequestTest {

    private ScheduleInterviewRequest scheduleInterviewRequest;

    @BeforeEach
    void setUp() {
        scheduleInterviewRequest = new ScheduleInterviewRequest();
    }

    @Test
    void testGetApplicationId_WhenNotSet_ShouldReturnNull() {
        assertNull(scheduleInterviewRequest.getApplicationId());
    }

    @Test
    void testSetApplicationId_WithValidValue_ShouldSetApplicationId() {
        Long applicationId = 123L;
        
        scheduleInterviewRequest.setApplicationId(applicationId);
        
        assertEquals(applicationId, scheduleInterviewRequest.getApplicationId());
    }

    @Test
    void testSetApplicationId_WithNull_ShouldSetApplicationIdToNull() {
        scheduleInterviewRequest.setApplicationId(null);
        
        assertNull(scheduleInterviewRequest.getApplicationId());
    }

    @Test
    void testGetScheduledAt_WhenNotSet_ShouldReturnNull() {
        assertNull(scheduleInterviewRequest.getScheduledAt());
    }

    @Test
    void testSetScheduledAt_WithValidValue_ShouldSetScheduledAt() {
        LocalDateTime scheduledAt = LocalDateTime.now();
        
        scheduleInterviewRequest.setScheduledAt(scheduledAt);
        
        assertEquals(scheduledAt, scheduleInterviewRequest.getScheduledAt());
    }

    @Test
    void testSetScheduledAt_WithNull_ShouldSetScheduledAtToNull() {
        scheduleInterviewRequest.setScheduledAt(null);
        
        assertNull(scheduleInterviewRequest.getScheduledAt());
    }

    @Test
    void testGetLocation_WhenNotSet_ShouldReturnNull() {
        assertNull(scheduleInterviewRequest.getLocation());
    }

    @Test
    void testSetLocation_WithValidValue_ShouldSetLocation() {
        String location = "Conference Room A";
        
        scheduleInterviewRequest.setLocation(location);
        
        assertEquals(location, scheduleInterviewRequest.getLocation());
    }

    @Test
    void testSetLocation_WithNull_ShouldSetLocationToNull() {
        scheduleInterviewRequest.setLocation(null);
        
        assertNull(scheduleInterviewRequest.getLocation());
    }

    @Test
    void testSetLocation_WithEmptyString_ShouldSetLocationToEmptyString() {
        String location = "";
        
        scheduleInterviewRequest.setLocation(location);
        
        assertEquals(location, scheduleInterviewRequest.getLocation());
    }

    @Test
    void testAllFieldsTogether_ShouldWorkCorrectly() {
        Long applicationId = 456L;
        LocalDateTime scheduledAt = LocalDateTime.of(2024, 1, 15, 10, 30);
        String location = "Online Meeting";
        
        scheduleInterviewRequest.setApplicationId(applicationId);
        scheduleInterviewRequest.setScheduledAt(scheduledAt);
        scheduleInterviewRequest.setLocation(location);
        
        assertEquals(applicationId, scheduleInterviewRequest.getApplicationId());
        assertEquals(scheduledAt, scheduleInterviewRequest.getScheduledAt());
        assertEquals(location, scheduleInterviewRequest.getLocation());
    }
}