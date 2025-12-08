package com.recruitment.backend_app.dtos.interview;

import java.time.LocalDateTime;

public class ScheduleInterviewRequest {
    private Long applicationId;
    private LocalDateTime scheduledAt;
    private String location;

    public Long getApplicationId() { return applicationId; }
    public void setApplicationId(Long applicationId) { this.applicationId = applicationId; }
    public LocalDateTime getScheduledAt() { return scheduledAt; }
    public void setScheduledAt(LocalDateTime scheduledAt) { this.scheduledAt = scheduledAt; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
}
