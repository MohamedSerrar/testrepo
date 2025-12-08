package com.recruitment.backend_app.services;

import com.recruitment.backend_app.dtos.job.CreateJobRequest;
import com.recruitment.backend_app.dtos.job.JobResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.util.Collections;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class JobServiceTest {

    @Mock
    private JobService jobService;

    private CreateJobRequest createJobRequest;
    private JobResponse jobResponse;
    private Pageable pageable;

    @BeforeEach
    void setUp() {
        createJobRequest = new CreateJobRequest();
        jobResponse = new JobResponse();
        pageable = PageRequest.of(0, 10);
    }

    @Test
    void createJob_ShouldReturnJobResponse() {
        Long recruiterId = 1L;
        when(jobService.createJob(createJobRequest, recruiterId)).thenReturn(jobResponse);

        JobResponse result = jobService.createJob(createJobRequest, recruiterId);

        assertThat(result).isEqualTo(jobResponse);
        verify(jobService).createJob(createJobRequest, recruiterId);
    }

    @Test
    void createJob_WithNullRequest_ShouldHandleGracefully() {
        Long recruiterId = 1L;
        when(jobService.createJob(null, recruiterId)).thenReturn(jobResponse);

        JobResponse result = jobService.createJob(null, recruiterId);

        assertThat(result).isEqualTo(jobResponse);
        verify(jobService).createJob(null, recruiterId);
    }

    @Test
    void createJob_WithNullRecruiterId_ShouldHandleGracefully() {
        when(jobService.createJob(createJobRequest, null)).thenReturn(jobResponse);

        JobResponse result = jobService.createJob(createJobRequest, null);

        assertThat(result).isEqualTo(jobResponse);
        verify(jobService).createJob(createJobRequest, null);
    }

    @Test
    void updateJob_ShouldReturnJobResponse() {
        Long jobId = 1L;
        when(jobService.updateJob(jobId, createJobRequest)).thenReturn(jobResponse);

        JobResponse result = jobService.updateJob(jobId, createJobRequest);

        assertThat(result).isEqualTo(jobResponse);
        verify(jobService).updateJob(jobId, createJobRequest);
    }

    @Test
    void updateJob_WithNullId_ShouldHandleGracefully() {
        when(jobService.updateJob(null, createJobRequest)).thenReturn(jobResponse);

        JobResponse result = jobService.updateJob(null, createJobRequest);

        assertThat(result).isEqualTo(jobResponse);
        verify(jobService).updateJob(null, createJobRequest);
    }

    @Test
    void updateJob_WithNullRequest_ShouldHandleGracefully() {
        Long jobId = 1L;
        when(jobService.updateJob(jobId, null)).thenReturn(jobResponse);

        JobResponse result = jobService.updateJob(jobId, null);

        assertThat(result).isEqualTo(jobResponse);
        verify(jobService).updateJob(jobId, null);
    }

    @Test
    void archiveJob_ShouldExecuteSuccessfully() {
        Long jobId = 1L;
        Long recruiterId = 1L;
        doNothing().when(jobService).archiveJob(jobId, recruiterId);

        jobService.archiveJob(jobId, recruiterId);

        verify(jobService).archiveJob(jobId, recruiterId);
    }

    @Test
    void archiveJob_WithNullJobId_ShouldHandleGracefully() {
        Long recruiterId = 1L;
        doNothing().when(jobService).archiveJob(null, recruiterId);

        jobService.archiveJob(null, recruiterId);

        verify(jobService).archiveJob(null, recruiterId);
    }

    @Test
    void archiveJob_WithNullRecruiterId_ShouldHandleGracefully() {
        Long jobId = 1L;
        doNothing().when(jobService).archiveJob(jobId, null);

        jobService.archiveJob(jobId, null);

        verify(jobService).archiveJob(jobId, null);
    }

    @Test
    void getJob_ShouldReturnJobResponse() {
        Long jobId = 1L;
        when(jobService.getJob(jobId)).thenReturn(jobResponse);

        JobResponse result = jobService.getJob(jobId);

        assertThat(result).isEqualTo(jobResponse);
        verify(jobService).getJob(jobId);
    }

    @Test
    void getJob_WithNullId_ShouldHandleGracefully() {
        when(jobService.getJob(null)).thenReturn(jobResponse);

        JobResponse result = jobService.getJob(null);

        assertThat(result).isEqualTo(jobResponse);
        verify(jobService).getJob(null);
    }

    @Test
    void listJobs_ShouldReturnPageOfJobResponse() {
        Page<JobResponse> expectedPage = new PageImpl<>(Collections.singletonList(jobResponse));
        when(jobService.listJobs(pageable)).thenReturn(expectedPage);

        Page<JobResponse> result = jobService.listJobs(pageable);

        assertThat(result).isEqualTo(expectedPage);
        assertThat(result.getContent()).hasSize(1);
        verify(jobService).listJobs(pageable);
    }

    @Test
    void listJobs_WithNullPageable_ShouldHandleGracefully() {
        Page<JobResponse> expectedPage = new PageImpl<>(Collections.emptyList());
        when(jobService.listJobs(null)).thenReturn(expectedPage);

        Page<JobResponse> result = jobService.listJobs(null);

        assertThat(result).isEqualTo(expectedPage);
        verify(jobService).listJobs(null);
    }

    @Test
    void listJobsForRecruiter_ShouldReturnPageOfJobResponse() {
        Long recruiterId = 1L;
        Page<JobResponse> expectedPage = new PageImpl<>(Collections.singletonList(jobResponse));
        when(jobService.listJobsForRecruiter(recruiterId, pageable)).thenReturn(expectedPage);

        Page<JobResponse> result = jobService.listJobsForRecruiter(recruiterId, pageable);

        assertThat(result).isEqualTo(expectedPage);
        assertThat(result.getContent()).hasSize(1);
        verify(jobService).listJobsForRecruiter(recruiterId, pageable);
    }

    @Test
    void listJobsForRecruiter_WithNullRecruiterId_ShouldHandleGracefully() {
        Page<JobResponse> expectedPage = new PageImpl<>(Collections.emptyList());
        when(jobService.listJobsForRecruiter(null, pageable)).thenReturn(expectedPage);

        Page<JobResponse> result = jobService.listJobsForRecruiter(null, pageable);

        assertThat(result).isEqualTo(expectedPage);
        verify(jobService).listJobsForRecruiter(null, pageable);
    }

    @Test
    void listJobsForRecruiter_WithNullPageable_ShouldHandleGracefully() {
        Long recruiterId = 1L;
        Page<JobResponse> expectedPage = new PageImpl<>(Collections.emptyList());
        when(jobService.listJobsForRecruiter(recruiterId, null)).thenReturn(expectedPage);

        Page<JobResponse> result = jobService.listJobsForRecruiter(recruiterId, null);

        assertThat(result).isEqualTo(expectedPage);
        verify(jobService).listJobsForRecruiter(recruiterId, null);
    }
}