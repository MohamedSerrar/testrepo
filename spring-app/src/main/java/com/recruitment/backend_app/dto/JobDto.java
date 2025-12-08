package com.recruitment.backend_app.dto;

import com.recruitment.backend_app.model.Job;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

public class JobDto {

    @Data
    public static class CreateRequest {
        @NotBlank(message = "Title is required")
        private String title;

        private String description;
        private String location;
        private String type;
        private Double salaryMin;
        private Double salaryMax;
        private List<String> requiredSkills;
    }

    @Data
    public static class UpdateRequest {
        private String title;
        private String description;
        private String location;
        private String type;
        private Double salaryMin;
        private Double salaryMax;
        private List<String> requiredSkills;
        private String status;
    }

    @Data
    public static class Response {
        private Long id;
        private String title;
        private String description;
        private String location;
        private String type;
        private Double salaryMin;
        private Double salaryMax;
        private List<String> requiredSkills;
        private String status;
        private Long recruiterId;
        private String recruiterName;
        private LocalDateTime createdAt;

        public static Response from(Job job) {
            Response response = new Response();
            response.setId(job.getId());
            response.setTitle(job.getTitle());
            response.setDescription(job.getDescription());
            response.setLocation(job.getLocation());
            response.setType(job.getType() != null ? job.getType().name() : null);
            response.setSalaryMin(job.getSalaryMin());
            response.setSalaryMax(job.getSalaryMax());
            response.setRequiredSkills(job.getRequiredSkills());
            response.setStatus(job.getStatus() != null ? job.getStatus().name() : null);
            response.setRecruiterId(job.getRecruiter().getId());
            response.setRecruiterName(job.getRecruiter().getFirstName() + " " + job.getRecruiter().getLastName());
            response.setCreatedAt(job.getCreatedAt());
            return response;
        }
    }
}
