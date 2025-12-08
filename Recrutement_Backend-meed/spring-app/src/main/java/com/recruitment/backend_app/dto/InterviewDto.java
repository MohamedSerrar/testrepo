package com.recruitment.backend_app.dto;

import com.recruitment.backend_app.model.Interview;
import lombok.Data;
import java.time.LocalDateTime;

public class InterviewDto {

    @Data
    public static class ScheduleRequest {
        private Long applicationId;
        private LocalDateTime scheduledAt;
        private String location;
        private String meetingLink;
        private String notes;
    }

    @Data
    public static class UpdateRequest {
        private LocalDateTime scheduledAt;
        private String location;
        private String meetingLink;
        private String notes;
        private String status;
    }

    @Data
    public static class Response {
        private Long id;
        private Long applicationId;
        private String applicantName;
        private String jobTitle;
        private LocalDateTime scheduledAt;
        private String location;
        private String meetingLink;
        private String notes;
        private String status;
        private LocalDateTime createdAt;

        public static Response from(Interview interview) {
            Response response = new Response();
            response.setId(interview.getId());
            response.setApplicationId(interview.getApplication().getId());
            response.setApplicantName(interview.getApplication().getApplicant().getFirstName() + " " + 
                                      interview.getApplication().getApplicant().getLastName());
            response.setJobTitle(interview.getApplication().getJob().getTitle());
            response.setScheduledAt(interview.getScheduledAt());
            response.setLocation(interview.getLocation());
            response.setMeetingLink(interview.getMeetingLink());
            response.setNotes(interview.getNotes());
            response.setStatus(interview.getStatus() != null ? interview.getStatus().name() : null);
            response.setCreatedAt(interview.getCreatedAt());
            return response;
        }
    }
}
