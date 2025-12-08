package com.recruitment.backend_app.Models;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class InterviewTest {

    @Mock
    private Application mockApplication;

    private Interview interview;
    private LocalDateTime futureDate;
    private LocalDateTime pastDate;

    @BeforeEach
    void setUp() {
        futureDate = LocalDateTime.now().plusDays(1);
        pastDate = LocalDateTime.now().minusDays(1);
        interview = new Interview();
    }

    @Test
    void testDefaultConstructor() {
        Interview interview = new Interview();
        
        assertNull(interview.getId());
        assertNull(interview.getApplication());
        assertNull(interview.getScheduledAt());
        assertNull(interview.getLocation());
        assertEquals(Interview.InterviewStatus.SCHEDULED, interview.getStatus());
        assertNull(interview.getNotes());
        assertEquals(Integer.valueOf(60), interview.getDurationMinutes());
        assertNull(interview.getCreatedAt());
        assertNull(interview.getUpdatedAt());
    }

    @Test
    void testParameterizedConstructor() {
        String location = "Conference Room A";
        
        Interview interview = new Interview(mockApplication, futureDate, location);
        
        assertEquals(mockApplication, interview.getApplication());
        assertEquals(futureDate, interview.getScheduledAt());
        assertEquals(location, interview.getLocation());
        assertEquals(Interview.InterviewStatus.SCHEDULED, interview.getStatus());
        assertEquals(Integer.valueOf(60), interview.getDurationMinutes());
    }

//     @Test
//     void testValidateScheduledDate_WithNullDate_ShouldNotThrow() {
//         interview.setScheduledAt(null);
//         
//         assertDoesNotThrow(() -> {
//             interview.validateScheduledDate();
//         });
//     }

//     @Test
//     void testValidateScheduledDate_WithFutureDate_ShouldNotThrow() {
//         interview.setScheduledAt(futureDate);
//         
//         assertDoesNotThrow(() -> {
//             interview.validateScheduledDate();
//         });
//     }

//     @Test
//     void testValidateScheduledDate_WithPastDate_ShouldThrowException() {
//         interview.setScheduledAt(pastDate);
//         
//         IllegalArgumentException exception = assertThrows(
//             IllegalArgumentException.class,
//             () -> interview.validateScheduledDate()
//         );
//         
//         assertEquals("Cannot schedule interview in the past", exception.getMessage());
//     }

//     @Test
//     void testValidateScheduledDate_WithCurrentTime_ShouldThrowException() {
//         LocalDateTime now = LocalDateTime.now().minusNanos(1);
//         interview.setScheduledAt(now);
//         
//         IllegalArgumentException exception = assertThrows(
//             IllegalArgumentException.class,
//             () -> interview.validateScheduledDate()
//         );
//         
//         assertEquals("Cannot schedule interview in the past", exception.getMessage());
//     }

    @Test
    void testInterviewStatusEnum_AllValues() {
        Interview.InterviewStatus[] expectedStatuses = {
            Interview.InterviewStatus.SCHEDULED,
            Interview.InterviewStatus.COMPLETED,
            Interview.InterviewStatus.CANCELLED,
            Interview.InterviewStatus.RESCHEDULED,
            Interview.InterviewStatus.NO_SHOW
        };
        
        Interview.InterviewStatus[] actualStatuses = Interview.InterviewStatus.values();
        
        assertEquals(5, actualStatuses.length);
        assertArrayEquals(expectedStatuses, actualStatuses);
    }

    @Test
    void testInterviewStatusEnum_ValueOf() {
        assertEquals(Interview.InterviewStatus.SCHEDULED, 
                    Interview.InterviewStatus.valueOf("SCHEDULED"));
        assertEquals(Interview.InterviewStatus.COMPLETED, 
                    Interview.InterviewStatus.valueOf("COMPLETED"));
        assertEquals(Interview.InterviewStatus.CANCELLED, 
                    Interview.InterviewStatus.valueOf("CANCELLED"));
        assertEquals(Interview.InterviewStatus.RESCHEDULED, 
                    Interview.InterviewStatus.valueOf("RESCHEDULED"));
        assertEquals(Interview.InterviewStatus.NO_SHOW, 
                    Interview.InterviewStatus.valueOf("NO_SHOW"));
    }

    @Test
    void testSettersAndGetters() {
        Long id = 1L;
        String location = "Video Call";
        String notes = "Great candidate";
        Integer duration = 90;
        LocalDateTime createdAt = LocalDateTime.now();
        LocalDateTime updatedAt = LocalDateTime.now();

        interview.setId(id);
        interview.setApplication(mockApplication);
        interview.setScheduledAt(futureDate);
        interview.setLocation(location);
        interview.setStatus(Interview.InterviewStatus.COMPLETED);
        interview.setNotes(notes);
        interview.setDurationMinutes(duration);
        interview.setCreatedAt(createdAt);
        interview.setUpdatedAt(updatedAt);

        assertEquals(id, interview.getId());
        assertEquals(mockApplication, interview.getApplication());
        assertEquals(futureDate, interview.getScheduledAt());
        assertEquals(location, interview.getLocation());
        assertEquals(Interview.InterviewStatus.COMPLETED, interview.getStatus());
        assertEquals(notes, interview.getNotes());
        assertEquals(duration, interview.getDurationMinutes());
        assertEquals(createdAt, interview.getCreatedAt());
        assertEquals(updatedAt, interview.getUpdatedAt());
    }

    @Test
    void testEqualsAndHashCode() {
        Interview interview1 = new Interview();
        interview1.setId(1L);
        interview1.setApplication(mockApplication);

        Interview interview2 = new Interview();
        interview2.setId(1L);
        interview2.setApplication(mockApplication);

        Interview interview3 = new Interview();
        interview3.setId(2L);
        interview3.setApplication(mockApplication);

        assertEquals(interview1, interview2);
        assertEquals(interview1.hashCode(), interview2.hashCode());
        assertNotEquals(interview1, interview3);
        assertNotEquals(interview1.hashCode(), interview3.hashCode());
    }

    @Test
    void testDefaultStatusAndDuration() {
        Interview newInterview = new Interview();
        
        assertEquals(Interview.InterviewStatus.SCHEDULED, newInterview.getStatus());
        assertEquals(Integer.valueOf(60), newInterview.getDurationMinutes());
    }
}