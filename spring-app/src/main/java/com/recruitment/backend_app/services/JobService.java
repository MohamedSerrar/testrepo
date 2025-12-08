package com.recruitment.backend_app.services;

import com.recruitment.backend_app.dtos.job.CreateJobRequest;
import com.recruitment.backend_app.dtos.job.JobResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface JobService {
    JobResponse createJob(CreateJobRequest req, Long recruiterId);
    JobResponse updateJob(Long id, CreateJobRequest req);
    void archiveJob(Long id, Long recruiterId);
    JobResponse getJob(Long id);
    Page<JobResponse> listJobs(Pageable pageable);
    Page<JobResponse> listJobsForRecruiter(Long recruiterId, Pageable pageable);
}
