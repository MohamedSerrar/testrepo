package com.recruitment.backend_app.services;

import com.recruitment.backend_app.dtos.application.ApplyToJobRequest;
import com.recruitment.backend_app.dtos.application.ApplicationResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ApplicationService {
    ApplicationResponse applyToJob(ApplyToJobRequest req, Long applicantId);
    void withdrawApplication(Long applicationId, Long applicantId);
    ApplicationResponse changeStatus(Long applicationId, String status, Long recruiterId);
    Page<ApplicationResponse> listApplicationsForJob(Long jobId, Pageable pageable);
    Page<ApplicationResponse> listApplicationsForApplicant(Long applicantId, Pageable pageable);
}
