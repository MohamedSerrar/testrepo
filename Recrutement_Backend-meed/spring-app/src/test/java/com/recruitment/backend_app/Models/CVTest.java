package com.recruitment.backend_app.Models;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CVTest {

    @Mock
    private ApplicantProfile mockApplicantProfile;

    @Mock
    private Application mockApplication;

    private CV cv;

    @BeforeEach
    void setUp() {
        cv = new CV();
    }

    @Test
    void testDefaultConstructor() {
        CV newCV = new CV();
        
        assertNull(newCV.getId());
        assertNull(newCV.getApplicantProfile());
        assertNull(newCV.getFileName());
        assertNull(newCV.getFileUrl());
        assertNull(newCV.getFileSize());
        assertNull(newCV.getParsedData());
        assertFalse(newCV.getIsPrimary());
        assertNull(newCV.getUploadedAt());
        assertNotNull(newCV.getApplications());
        assertTrue(newCV.getApplications().isEmpty());
    }

    @Test
    void testParameterizedConstructor() {
        String fileName = "resume.pdf";
        String fileUrl = "https://s3.amazonaws.com/bucket/resume.pdf";
        
        CV newCV = new CV(mockApplicantProfile, fileName, fileUrl);
        
        assertEquals(mockApplicantProfile, newCV.getApplicantProfile());
        assertEquals(fileName, newCV.getFileName());
        assertEquals(fileUrl, newCV.getFileUrl());
        assertFalse(newCV.getIsPrimary());
        assertNotNull(newCV.getApplications());
        assertTrue(newCV.getApplications().isEmpty());
    }

    @Test
    void testAddApplication() {
        cv.addApplication(mockApplication);
        
        assertTrue(cv.getApplications().contains(mockApplication));
        assertEquals(1, cv.getApplications().size());
    }

    @Test
    void testAddMultipleApplications() {
        Application mockApplication2 = org.mockito.Mockito.mock(Application.class);
        
        cv.addApplication(mockApplication);
        cv.addApplication(mockApplication2);
        
        assertTrue(cv.getApplications().contains(mockApplication));
        assertTrue(cv.getApplications().contains(mockApplication2));
        assertEquals(2, cv.getApplications().size());
    }

    @Test
    void testRemoveApplication() {
        cv.addApplication(mockApplication);
        
        cv.removeApplication(mockApplication);
        
        assertFalse(cv.getApplications().contains(mockApplication));
        assertEquals(0, cv.getApplications().size());
    }

    @Test
    void testRemoveNonExistentApplication() {
        Application mockApplication2 = org.mockito.Mockito.mock(Application.class);
        cv.addApplication(mockApplication);
        
        cv.removeApplication(mockApplication2);
        
        assertTrue(cv.getApplications().contains(mockApplication));
        assertEquals(1, cv.getApplications().size());
    }

    @Test
    void testSettersAndGetters() {
        Long id = 1L;
        String fileName = "test.pdf";
        String fileUrl = "http://example.com/test.pdf";
        Long fileSize = 1024L;
        String parsedData = "{\"skills\":[\"Java\",\"Spring\"]}";
        Boolean isPrimary = true;
        LocalDateTime uploadedAt = LocalDateTime.now();

        cv.setId(id);
        cv.setApplicantProfile(mockApplicantProfile);
        cv.setFileName(fileName);
        cv.setFileUrl(fileUrl);
        cv.setFileSize(fileSize);
        cv.setParsedData(parsedData);
        cv.setIsPrimary(isPrimary);
        cv.setUploadedAt(uploadedAt);

        assertEquals(id, cv.getId());
        assertEquals(mockApplicantProfile, cv.getApplicantProfile());
        assertEquals(fileName, cv.getFileName());
        assertEquals(fileUrl, cv.getFileUrl());
        assertEquals(fileSize, cv.getFileSize());
        assertEquals(parsedData, cv.getParsedData());
        assertEquals(isPrimary, cv.getIsPrimary());
        assertEquals(uploadedAt, cv.getUploadedAt());
    }

    @Test
    void testEqualsAndHashCode() {
        CV cv1 = new CV();
        CV cv2 = new CV();
        
        cv1.setId(1L);
        cv1.setApplicantProfile(mockApplicantProfile);
        
        cv2.setId(1L);
        cv2.setApplicantProfile(mockApplicantProfile);
        
        assertEquals(cv1, cv2);
        assertEquals(cv1.hashCode(), cv2.hashCode());
    }

    @Test
    void testEqualsWithDifferentIds() {
        CV cv1 = new CV();
        CV cv2 = new CV();
        
        cv1.setId(1L);
        cv1.setApplicantProfile(mockApplicantProfile);
        
        cv2.setId(2L);
        cv2.setApplicantProfile(mockApplicantProfile);
        
        assertNotEquals(cv1, cv2);
    }

    @Test
    void testEqualsWithDifferentApplicantProfiles() {
        ApplicantProfile mockApplicantProfile2 = org.mockito.Mockito.mock(ApplicantProfile.class);
        CV cv1 = new CV();
        CV cv2 = new CV();
        
        cv1.setId(1L);
        cv1.setApplicantProfile(mockApplicantProfile);
        
        cv2.setId(1L);
        cv2.setApplicantProfile(mockApplicantProfile2);
        
        assertNotEquals(cv1, cv2);
    }

    @Test
    void testDefaultIsPrimaryValue() {
        CV newCV = new CV();
        assertFalse(newCV.getIsPrimary());
    }

    @Test
    void testApplicationsInitialization() {
        CV newCV = new CV();
        assertNotNull(newCV.getApplications());
        assertTrue(newCV.getApplications() instanceof ArrayList);
        assertTrue(newCV.getApplications().isEmpty());
    }

    @Test
    void testNullApplicationHandling() {
        assertDoesNotThrow(() -> cv.addApplication(null));
        assertTrue(cv.getApplications().contains(null));
        
        assertDoesNotThrow(() -> cv.removeApplication(null));
        assertFalse(cv.getApplications().contains(null));
    }
}