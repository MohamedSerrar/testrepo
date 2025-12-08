package com.recruitment.backend_app.service;

import com.recruitment.backend_app.dto.ApplicationDto.*;
import com.recruitment.backend_app.model.Application;
import com.recruitment.backend_app.model.Job;
import com.recruitment.backend_app.model.User;
import com.recruitment.backend_app.repository.ApplicationRepository;
import com.recruitment.backend_app.repository.JobRepository;
import com.recruitment.backend_app.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ApplicationService {

    private final ApplicationRepository applicationRepository;
    private final JobRepository jobRepository;
    private final UserRepository userRepository;

    @Transactional
    public Response apply(ApplyRequest request, Long applicantId) {
        if (applicationRepository.existsByApplicantIdAndJobId(applicantId, request.getJobId())) {
            throw new RuntimeException("You have already applied for this job");
        }

        User applicant = userRepository.findById(applicantId)
                .orElseThrow(() -> new RuntimeException("Applicant not found"));

        Job job = jobRepository.findById(request.getJobId())
                .orElseThrow(() -> new RuntimeException("Job not found"));

        if (job.getStatus() != Job.Status.OPEN) {
            throw new RuntimeException("Job is not open for applications");
        }

        Application application = new Application();
        application.setJob(job);
        application.setApplicant(applicant);
        application.setCoverLetter(request.getCoverLetter());
        application.setCvPath(request.getCvPath());

        application = applicationRepository.save(application);
        return Response.from(application);
    }

    public Response getApplication(Long id) {
        Application application = applicationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Application not found"));
        return Response.from(application);
    }

    public Page<Response> getApplicantApplications(Long applicantId, Pageable pageable) {
        User applicant = userRepository.findById(applicantId)
                .orElseThrow(() -> new RuntimeException("Applicant not found"));
        return applicationRepository.findByApplicant(applicant, pageable)
                .map(Response::from);
    }

    public Page<Response> getJobApplications(Long jobId, Pageable pageable) {
        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new RuntimeException("Job not found"));
        return applicationRepository.findByJob(job, pageable)
                .map(Response::from);
    }

    public Page<Response> getRecruiterApplications(Long recruiterId, Pageable pageable) {
        return applicationRepository.findByJobRecruiterId(recruiterId, pageable)
                .map(Response::from);
    }

    @Transactional
    public Response updateStatus(Long id, UpdateStatusRequest request, Long recruiterId) {
        Application application = applicationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Application not found"));

        if (!application.getJob().getRecruiter().getId().equals(recruiterId)) {
            throw new RuntimeException("Not authorized to update this application");
        }

        application.setStatus(Application.Status.valueOf(request.getStatus()));
        application = applicationRepository.save(application);
        return Response.from(application);
    }

    @Transactional
    public void withdraw(Long id, Long applicantId) {
        Application application = applicationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Application not found"));

        if (!application.getApplicant().getId().equals(applicantId)) {
            throw new RuntimeException("Not authorized to withdraw this application");
        }

        application.setStatus(Application.Status.WITHDRAWN);
        applicationRepository.save(application);
    }
}
