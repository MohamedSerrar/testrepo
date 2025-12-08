package com.recruitment.backend_app.service;

import com.recruitment.backend_app.dto.JobDto.*;
import com.recruitment.backend_app.model.Job;
import com.recruitment.backend_app.model.User;
import com.recruitment.backend_app.model.Application;
import com.recruitment.backend_app.model.Interview;
import com.recruitment.backend_app.repository.JobRepository;
import com.recruitment.backend_app.repository.UserRepository;
import com.recruitment.backend_app.repository.ApplicationRepository;
import com.recruitment.backend_app.repository.InterviewRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class JobService {

    private final JobRepository jobRepository;
    private final UserRepository userRepository;
    private final ApplicationRepository applicationRepository;
    private final InterviewRepository interviewRepository;

    @Transactional
    public Response createJob(CreateRequest request, Long recruiterId) {
        User recruiter = userRepository.findById(recruiterId)
                .orElseThrow(() -> new RuntimeException("Recruiter not found"));

        Job job = new Job();
        job.setTitle(request.getTitle());
        job.setDescription(request.getDescription());
        job.setLocation(request.getLocation());
        if (request.getType() != null) {
            job.setType(Job.JobType.valueOf(request.getType()));
        }
        job.setSalaryMin(request.getSalaryMin());
        job.setSalaryMax(request.getSalaryMax());
        job.setRequiredSkills(request.getRequiredSkills());
        job.setRecruiter(recruiter);

        job = jobRepository.save(job);
        return Response.from(job);
    }

    public Response getJob(Long id) {
        Job job = jobRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Job not found"));
        return Response.from(job);
    }

    public Page<Response> getOpenJobs(Pageable pageable) {
        return jobRepository.findByStatus(Job.Status.OPEN, pageable)
                .map(Response::from);
    }

    public Page<Response> searchJobs(String keyword, Pageable pageable) {
        return jobRepository.searchByKeyword(keyword, pageable)
                .map(Response::from);
    }

    public Page<Response> getRecruiterJobs(Long recruiterId, Pageable pageable) {
        User recruiter = userRepository.findById(recruiterId)
                .orElseThrow(() -> new RuntimeException("Recruiter not found"));
        return jobRepository.findByRecruiter(recruiter, pageable)
                .map(Response::from);
    }

    @Transactional
    public Response updateJob(Long id, UpdateRequest request, Long recruiterId) {
        Job job = jobRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Job not found"));

        if (!job.getRecruiter().getId().equals(recruiterId)) {
            throw new RuntimeException("Not authorized to update this job");
        }

        if (request.getTitle() != null) job.setTitle(request.getTitle());
        if (request.getDescription() != null) job.setDescription(request.getDescription());
        if (request.getLocation() != null) job.setLocation(request.getLocation());
        if (request.getType() != null) job.setType(Job.JobType.valueOf(request.getType()));
        if (request.getSalaryMin() != null) job.setSalaryMin(request.getSalaryMin());
        if (request.getSalaryMax() != null) job.setSalaryMax(request.getSalaryMax());
        if (request.getRequiredSkills() != null) job.setRequiredSkills(request.getRequiredSkills());
        if (request.getStatus() != null) job.setStatus(Job.Status.valueOf(request.getStatus()));

        job = jobRepository.save(job);
        return Response.from(job);
    }

    @Transactional
    public void deleteJob(Long id, Long recruiterId) {
        Job job = jobRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Job not found"));

        if (!job.getRecruiter().getId().equals(recruiterId)) {
            throw new RuntimeException("Not authorized to delete this job");
        }

        List<Application> applications = applicationRepository.findAllByJob(job);

        if (!applications.isEmpty()) {
            List<Interview> interviews = interviewRepository.findByApplicationIn(applications);
            if (!interviews.isEmpty()) {
                interviewRepository.deleteAll(interviews);
            }
            applicationRepository.deleteAll(applications);
        }

        jobRepository.delete(job);
    }
}
