package com.recruitment.backend_app.dto;

import com.recruitment.backend_app.model.Application;
import lombok.Data;
import java.time.LocalDateTime;

public class ApplicationDto {

    @Data
    public static class ApplyRequest {
        private Long jobId;
        private String coverLetter;
        private String cvPath;
    }

    @Data
    public static class UpdateStatusRequest {
        private String status;
    }

    @Data
    public static class Response {
        private Long id;
        private Long jobId;
        private String jobTitle;
        private Long applicantId;
        private String applicantName;
        private String coverLetter;
        private String cvPath;
        private String status;
        private Double matchingScore;
        private LocalDateTime appliedAt;

        public static Response from(Application app) {
            Response response = new Response();
            response.setId(app.getId());
            response.setJobId(app.getJob().getId());
            response.setJobTitle(app.getJob().getTitle());
            response.setApplicantId(app.getApplicant().getId());
            response.setApplicantName(app.getApplicant().getFirstName() + " " + app.getApplicant().getLastName());
            response.setCoverLetter(app.getCoverLetter());
            response.setCvPath(app.getCvPath());
            response.setStatus(app.getStatus() != null ? app.getStatus().name() : null);
            response.setMatchingScore(app.getMatchingScore());
            response.setAppliedAt(app.getAppliedAt());
            return response;
        }
    }
}
