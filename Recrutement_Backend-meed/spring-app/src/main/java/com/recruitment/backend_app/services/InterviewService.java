package com.recruitment.backend_app.services;

import com.recruitment.backend_app.dtos.interview.ScheduleInterviewRequest;
import java.util.List;

public interface InterviewService {
    void scheduleInterview(ScheduleInterviewRequest req, Long recruiterId);
    void rescheduleInterview(Long interviewId, ScheduleInterviewRequest req, Long recruiterId);
    void cancelInterview(Long interviewId, Long recruiterId);
    void markCompleted(Long interviewId, Long recruiterId);
    List<?> listUpcomingForRecruiter(Long recruiterId);
    List<?> listUpcomingForApplicant(Long applicantId);
}
