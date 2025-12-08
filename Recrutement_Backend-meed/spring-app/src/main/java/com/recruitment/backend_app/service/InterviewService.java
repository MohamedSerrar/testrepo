package com.recruitment.backend_app.service;

import com.recruitment.backend_app.dto.InterviewDto.*;
import com.recruitment.backend_app.model.Application;
import com.recruitment.backend_app.model.Interview;
import com.recruitment.backend_app.repository.ApplicationRepository;
import com.recruitment.backend_app.repository.InterviewRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class InterviewService {

    private final InterviewRepository interviewRepository;
    private final ApplicationRepository applicationRepository;

    @Transactional
    public Response scheduleInterview(ScheduleRequest request, Long recruiterId) {
        Application application = applicationRepository.findById(request.getApplicationId())
                .orElseThrow(() -> new RuntimeException("Application not found"));

        if (!application.getJob().getRecruiter().getId().equals(recruiterId)) {
            throw new RuntimeException("Not authorized to schedule interview for this application");
        }

        Interview interview = new Interview();
        interview.setApplication(application);
        interview.setScheduledAt(request.getScheduledAt());
        interview.setLocation(request.getLocation());
        interview.setMeetingLink(request.getMeetingLink());
        interview.setNotes(request.getNotes());

        // Update application status
        application.setStatus(Application.Status.INTERVIEWED);
        applicationRepository.save(application);

        interview = interviewRepository.save(interview);
        return Response.from(interview);
    }

    public Response getInterview(Long id) {
        Interview interview = interviewRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Interview not found"));
        return Response.from(interview);
    }

    public List<Response> getApplicantInterviews(Long applicantId) {
        return interviewRepository.findByApplicationApplicantId(applicantId)
                .stream()
                .map(Response::from)
                .collect(Collectors.toList());
    }

    public List<Response> getRecruiterInterviews(Long recruiterId) {
        return interviewRepository.findByApplicationJobRecruiterId(recruiterId)
                .stream()
                .map(Response::from)
                .collect(Collectors.toList());
    }

    public List<Response> getUpcomingInterviews(LocalDateTime from, LocalDateTime to) {
        return interviewRepository.findByScheduledAtBetween(from, to)
                .stream()
                .map(Response::from)
                .collect(Collectors.toList());
    }

    @Transactional
    public Response updateInterview(Long id, UpdateRequest request, Long recruiterId) {
        Interview interview = interviewRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Interview not found"));

        if (!interview.getApplication().getJob().getRecruiter().getId().equals(recruiterId)) {
            throw new RuntimeException("Not authorized to update this interview");
        }

        if (request.getScheduledAt() != null) interview.setScheduledAt(request.getScheduledAt());
        if (request.getLocation() != null) interview.setLocation(request.getLocation());
        if (request.getMeetingLink() != null) interview.setMeetingLink(request.getMeetingLink());
        if (request.getNotes() != null) interview.setNotes(request.getNotes());
        if (request.getStatus() != null) interview.setStatus(Interview.Status.valueOf(request.getStatus()));

        interview = interviewRepository.save(interview);
        return Response.from(interview);
    }

    @Transactional
    public void cancelInterview(Long id, Long recruiterId) {
        Interview interview = interviewRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Interview not found"));

        if (!interview.getApplication().getJob().getRecruiter().getId().equals(recruiterId)) {
            throw new RuntimeException("Not authorized to cancel this interview");
        }

        interview.setStatus(Interview.Status.CANCELLED);
        interviewRepository.save(interview);
    }
}
