package com.recruitment.backend_app.dtos.application;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ApplyToJobRequestTest {

    private ApplyToJobRequest applyToJobRequest;

    @BeforeEach
    void setUp() {
        applyToJobRequest = new ApplyToJobRequest();
    }

    @Test
    void testInitialState() {
        assertNull(applyToJobRequest.getJobId());
        assertNull(applyToJobRequest.getCvId());
        assertNull(applyToJobRequest.getCoverLetter());
    }

    @Test
    void testSetAndGetJobId() {
        Long jobId = 123L;
        applyToJobRequest.setJobId(jobId);
        assertEquals(jobId, applyToJobRequest.getJobId());
    }

    @Test
    void testSetJobIdWithNull() {
        applyToJobRequest.setJobId(null);
        assertNull(applyToJobRequest.getJobId());
    }

    @Test
    void testSetAndGetCvId() {
        Long cvId = 456L;
        applyToJobRequest.setCvId(cvId);
        assertEquals(cvId, applyToJobRequest.getCvId());
    }

    @Test
    void testSetCvIdWithNull() {
        applyToJobRequest.setCvId(null);
        assertNull(applyToJobRequest.getCvId());
    }

    @Test
    void testSetAndGetCoverLetter() {
        String coverLetter = "I am very interested in this position";
        applyToJobRequest.setCoverLetter(coverLetter);
        assertEquals(coverLetter, applyToJobRequest.getCoverLetter());
    }

    @Test
    void testSetCoverLetterWithNull() {
        applyToJobRequest.setCoverLetter(null);
        assertNull(applyToJobRequest.getCoverLetter());
    }

    @Test
    void testSetCoverLetterWithEmptyString() {
        String emptyCoverLetter = "";
        applyToJobRequest.setCoverLetter(emptyCoverLetter);
        assertEquals(emptyCoverLetter, applyToJobRequest.getCoverLetter());
    }

    @Test
    void testAllFieldsSetTogether() {
        Long jobId = 789L;
        Long cvId = 101L;
        String coverLetter = "Test cover letter";

        applyToJobRequest.setJobId(jobId);
        applyToJobRequest.setCvId(cvId);
        applyToJobRequest.setCoverLetter(coverLetter);

        assertEquals(jobId, applyToJobRequest.getJobId());
        assertEquals(cvId, applyToJobRequest.getCvId());
        assertEquals(coverLetter, applyToJobRequest.getCoverLetter());
    }
}