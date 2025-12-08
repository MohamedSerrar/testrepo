package com.recruitment.backend_app.dtos.job;

public class CreateJobRequest {
    private String title;
    private String description;
    // add other fields later

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
