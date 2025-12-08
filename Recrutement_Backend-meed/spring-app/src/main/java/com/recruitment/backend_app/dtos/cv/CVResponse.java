package com.recruitment.backend_app.dtos.cv;

public class CVResponse {
    private Long id;
    private String fileUrl;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getFileUrl() { return fileUrl; }
    public void setFileUrl(String fileUrl) { this.fileUrl = fileUrl; }
}
