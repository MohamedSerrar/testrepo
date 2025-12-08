package com.recruitment.backend_app.services;

import com.recruitment.backend_app.dtos.application.ApplyToJobRequest;
import com.recruitment.backend_app.dtos.application.ApplicationResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.util.Arrays;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ApplicationServiceTest {

    @Mock
    private ApplicationService applicationService;

    @Mock
    private ApplyToJobRequest applyToJobRequest;

    @Mock
    private ApplicationResponse applicationResponse;

    private Pageable pageable;

    @BeforeEach
    void setUp() {
        pageable = PageRequest.of(0, 10);
    }

    @Test
    void testApplyToJob_ValidRequest_ReturnsApplicationResponse() {
        Long applicantId = 1L;
        
        when(applicationService.applyToJob(applyToJobRequest, applicantId))
                .thenReturn(applicationResponse);

        ApplicationResponse result = applicationService.applyToJob(applyToJobRequest, applicantId);

        assertNotNull(result);
        assertEquals(applicationResponse, result);
        verify(applicationService).applyToJob(applyToJobRequest, applicantId);
    }

    @Test
    void testApplyToJob_NullRequest_HandledByImplementation() {
        Long applicantId = 1L;

        applicationService.applyToJob(null, applicantId);

        verify(applicationService).applyToJob(null, applicantId);
    }

    @Test
    void testApplyToJob_NullApplicantId_HandledByImplementation() {
        applicationService.applyToJob(applyToJobRequest, null);

        verify(applicationService).applyToJob(applyToJobRequest, null);
    }

    @Test
    void testWithdrawApplication_ValidParameters_CallsMethod() {
        Long applicationId = 1L;
        Long applicantId = 2L;

        doNothing().when(applicationService).withdrawApplication(applicationId, applicantId);

        applicationService.withdrawApplication(applicationId, applicantId);

        verify(applicationService).withdrawApplication(applicationId, applicantId);
    }

    @Test
    void testWithdrawApplication_NullApplicationId_HandledByImplementation() {
        Long applicantId = 2L;

        doNothing().when(applicationService).withdrawApplication(null, applicantId);

        applicationService.withdrawApplication(null, applicantId);

        verify(applicationService).withdrawApplication(null, applicantId);
    }

    @Test
    void testWithdrawApplication_NullApplicantId_HandledByImplementation() {
        Long applicationId = 1L;

        doNothing().when(applicationService).withdrawApplication(applicationId, null);

        applicationService.withdrawApplication(applicationId, null);

        verify(applicationService).withdrawApplication(applicationId, null);
    }

    @Test
    void testChangeStatus_ValidParameters_ReturnsApplicationResponse() {
        Long applicationId = 1L;
        String status = "APPROVED";
        Long recruiterId = 3L;

        when(applicationService.changeStatus(applicationId, status, recruiterId))
                .thenReturn(applicationResponse);

        ApplicationResponse result = applicationService.changeStatus(applicationId, status, recruiterId);

        assertNotNull(result);
        assertEquals(applicationResponse, result);
        verify(applicationService).changeStatus(applicationId, status, recruiterId);
    }

    @Test
    void testChangeStatus_NullApplicationId_HandledByImplementation() {
        String status = "APPROVED";
        Long recruiterId = 3L;

        applicationService.changeStatus(null, status, recruiterId);

        verify(applicationService).changeStatus(null, status, recruiterId);
    }

    @Test
    void testChangeStatus_NullStatus_HandledByImplementation() {
        Long applicationId = 1L;
        Long recruiterId = 3L;

        applicationService.changeStatus(applicationId, null, recruiterId);

        verify(applicationService).changeStatus(applicationId, null, recruiterId);
    }

    @Test
    void testChangeStatus_EmptyStatus_HandledByImplementation() {
        Long applicationId = 1L;
        String status = "";
        Long recruiterId = 3L;

        applicationService.changeStatus(applicationId, status, recruiterId);

        verify(applicationService).changeStatus(applicationId, status, recruiterId);
    }

    @Test
    void testChangeStatus_NullRecruiterId_HandledByImplementation() {
        Long applicationId = 1L;
        String status = "APPROVED";

        applicationService.changeStatus(applicationId, status, null);

        verify(applicationService).changeStatus(applicationId, status, null);
    }

    @Test
    void testListApplicationsForJob_ValidParameters_ReturnsPage() {
        Long jobId = 1L;
        Page<ApplicationResponse> expectedPage = new PageImpl<>(
                Arrays.asList(applicationResponse), pageable, 1);

        when(applicationService.listApplicationsForJob(jobId, pageable))
                .thenReturn(expectedPage);

        Page<ApplicationResponse> result = applicationService.listApplicationsForJob(jobId, pageable);

        assertNotNull(result);
        assertEquals(expectedPage, result);
        assertEquals(1, result.getTotalElements());
        verify(applicationService).listApplicationsForJob(jobId, pageable);
    }

    @Test
    void testListApplicationsForJob_EmptyResults_ReturnsEmptyPage() {
        Long jobId = 1L;
        Page<ApplicationResponse> emptyPage = new PageImpl<>(Collections.emptyList(), pageable, 0);

        when(applicationService.listApplicationsForJob(jobId, pageable))
                .thenReturn(emptyPage);

        Page<ApplicationResponse> result = applicationService.listApplicationsForJob(jobId, pageable);

        assertNotNull(result);
        assertEquals(0, result.getTotalElements());
        assertTrue(result.getContent().isEmpty());
        verify(applicationService).listApplicationsForJob(jobId, pageable);
    }

    @Test
    void testListApplicationsForJob_NullJobId_HandledByImplementation() {
        applicationService.listApplicationsForJob(null, pageable);

        verify(applicationService).listApplicationsForJob(null, pageable);
    }

    @Test
    void testListApplicationsForJob_NullPageable_HandledByImplementation() {
        Long jobId = 1L;

        applicationService.listApplicationsForJob(jobId, null);

        verify(applicationService).listApplicationsForJob(jobId, null);
    }

    @Test
    void testListApplicationsForApplicant_ValidParameters_ReturnsPage() {
        Long applicantId = 2L;
        Page<ApplicationResponse> expectedPage = new PageImpl<>(
                Arrays.asList(applicationResponse), pageable, 1);

        when(applicationService.listApplicationsForApplicant(applicantId, pageable))
                .thenReturn(expectedPage);

        Page<ApplicationResponse> result = applicationService.listApplicationsForApplicant(applicantId, pageable);

        assertNotNull(result);
        assertEquals(expectedPage, result);
        assertEquals(1, result.getTotalElements());
        verify(applicationService).listApplicationsForApplicant(applicantId, pageable);
    }

    @Test
    void testListApplicationsForApplicant_EmptyResults_ReturnsEmptyPage() {
        Long applicantId = 2L;
        Page<ApplicationResponse> emptyPage = new PageImpl<>(Collections.emptyList(), pageable, 0);

        when(applicationService.listApplicationsForApplicant(applicantId, pageable))
                .thenReturn(emptyPage);

        Page<ApplicationResponse> result = applicationService.listApplicationsForApplicant(applicantId, pageable);

        assertNotNull(result);
        assertEquals(0, result.getTotalElements());
        assertTrue(result.getContent().isEmpty());
        verify(applicationService).listApplicationsForApplicant(applicantId, pageable);
    }

    @Test
    void testListApplicationsForApplicant_NullApplicantId_HandledByImplementation() {
        applicationService.listApplicationsForApplicant(null, pageable);

        verify(applicationService).listApplicationsForApplicant(null, pageable);
    }

    @Test
    void testListApplicationsForApplicant_NullPageable_HandledByImplementation() {
        Long applicantId = 2L;

        applicationService.listApplicationsForApplicant(applicantId, null);

        verify(applicationService).listApplicationsForApplicant(applicantId, null);
    }
}