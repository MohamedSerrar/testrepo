package com.recruitment.backend_app.Models;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ApplicationTest {

    @Mock
    private ApplicantProfile mockApplicantProfile;

    @Mock
    private Job mockJob;

    @Mock
    private CV mockCv;

    @Mock
    private Message mockMessage;

    @Mock
    private Interview mockInterview;

    @Mock
    private ApplicantProfile mockCvOwner;

    private Application application;

    @BeforeEach
    void setUp() {
        application = new Application();
        application.setMessages(new ArrayList<>());
    }

    @Test
    void testNoArgsConstructor() {
        Application app = new Application();
        
        assertNull(app.getId());
        assertNull(app.getApplicantProfile());
        assertNull(app.getJob());
        assertNull(app.getCv());
        assertNull(app.getCoverLetter());
        assertEquals(Application.ApplicationStatus.PENDING, app.getStatus());
        assertNotNull(app.getMessages());
        assertTrue(app.getMessages().isEmpty());
    }

    @Test
    void testParameterizedConstructor() {
        String coverLetter = "Test cover letter";
        
        Application app = new Application(mockApplicantProfile, mockJob, mockCv, coverLetter);
        
        assertEquals(mockApplicantProfile, app.getApplicantProfile());
        assertEquals(mockJob, app.getJob());
        assertEquals(mockCv, app.getCv());
        assertEquals(coverLetter, app.getCoverLetter());
        assertNotNull(app.getAppliedAt());
    }

    @Test
    void testAddMessage() {
        application.addMessage(mockMessage);
        
        assertTrue(application.getMessages().contains(mockMessage));
        verify(mockMessage).setApplication(application);
    }

    @Test
    void testRemoveMessage() {
        application.getMessages().add(mockMessage);
        
        application.removeMessage(mockMessage);
        
        assertFalse(application.getMessages().contains(mockMessage));
        verify(mockMessage).setApplication(null);
    }

    @Test
    void testSetInterviewWithNullInterview() {
        application.setInterview(null);
        
        assertNull(application.getInterview());
    }

    @Test
    void testSetInterviewWithNonNullInterview() {
        application.setInterview(mockInterview);
        
        assertEquals(mockInterview, application.getInterview());
        verify(mockInterview).setApplication(application);
    }

    @Test
    void testPrePersistSetsAppliedAtWhenNull() {
        application.setAppliedAt(null);
        
        application.prePersist();
        
        assertNotNull(application.getAppliedAt());
    }

    @Test
    void testPrePersistDoesNotOverrideExistingAppliedAt() {
        LocalDateTime existingDate = LocalDateTime.now().minusDays(1);
        application.setAppliedAt(existingDate);
        
        application.prePersist();
        
        assertEquals(existingDate, application.getAppliedAt());
    }

    @Test
    void testPrePersistSetsStatusWhenNull() {
        application.setStatus(null);
        
        application.prePersist();
        
        assertEquals(Application.ApplicationStatus.PENDING, application.getStatus());
    }

    @Test
    void testPrePersistDoesNotOverrideExistingStatus() {
        application.setStatus(Application.ApplicationStatus.REVIEWED);
        
        application.prePersist();
        
        assertEquals(Application.ApplicationStatus.REVIEWED, application.getStatus());
    }

    @Test
    void testValidateApplicationWithValidCv() {
        when(mockApplicantProfile.getId()).thenReturn(1L);
        when(mockCv.getApplicantProfile()).thenReturn(mockApplicantProfile);
        when(mockJob.getStatus()).thenReturn(Job.JobStatus.OPEN);
        
        application.setApplicantProfile(mockApplicantProfile);
        application.setCv(mockCv);
        application.setJob(mockJob);
        
        assertDoesNotThrow(() -> application.prePersist());
    }

    @Test
    void testValidateApplicationThrowsExceptionWhenCvBelongsToWrongApplicant() {
        when(mockApplicantProfile.getId()).thenReturn(1L);
        when(mockCvOwner.getId()).thenReturn(2L);
        when(mockCv.getApplicantProfile()).thenReturn(mockCvOwner);
        
        application.setApplicantProfile(mockApplicantProfile);
        application.setCv(mockCv);
        
        IllegalStateException exception = assertThrows(IllegalStateException.class, 
            () -> application.prePersist());
        assertEquals("CV does not belong to this applicant", exception.getMessage());
    }

    @Test
    void testValidateApplicationThrowsExceptionWhenJobIsNotOpen() {
        when(mockJob.getStatus()).thenReturn(Job.JobStatus.CLOSED);
        
        application.setJob(mockJob);
        application.setId(null); // New application
        
        IllegalStateException exception = assertThrows(IllegalStateException.class, 
            () -> application.prePersist());
        assertEquals("Cannot apply to non-open job", exception.getMessage());
    }

    @Test
    void testValidateApplicationAllowsNonOpenJobForExistingApplication() {
        when(mockJob.getStatus()).thenReturn(Job.JobStatus.CLOSED);
        
        application.setJob(mockJob);
        application.setId(1L); // Existing application
        
        assertDoesNotThrow(() -> application.prePersist());
    }

    @Test
    void testValidateApplicationWithNullCv() {
        application.setApplicantProfile(mockApplicantProfile);
        application.setCv(null);
        
        assertDoesNotThrow(() -> application.prePersist());
    }

    @Test
    void testValidateApplicationWithNullApplicantProfile() {
        application.setApplicantProfile(null);
        application.setCv(mockCv);
        
        assertDoesNotThrow(() -> application.prePersist());
    }

    @Test
    void testApplicationStatusEnum() {
        assertEquals(7, Application.ApplicationStatus.values().length);
        assertEquals(Application.ApplicationStatus.PENDING, Application.ApplicationStatus.valueOf("PENDING"));
        assertEquals(Application.ApplicationStatus.REVIEWED, Application.ApplicationStatus.valueOf("REVIEWED"));
        assertEquals(Application.ApplicationStatus.SHORTLISTED, Application.ApplicationStatus.valueOf("SHORTLISTED"));
        assertEquals(Application.ApplicationStatus.INTERVIEW, Application.ApplicationStatus.valueOf("INTERVIEW"));
        assertEquals(Application.ApplicationStatus.ACCEPTED, Application.ApplicationStatus.valueOf("ACCEPTED"));
        assertEquals(Application.ApplicationStatus.REJECTED, Application.ApplicationStatus.valueOf("REJECTED"));
        assertEquals(Application.ApplicationStatus.WITHDRAWN, Application.ApplicationStatus.valueOf("WITHDRAWN"));
    }
}