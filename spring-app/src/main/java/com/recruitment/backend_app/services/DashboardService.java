package com.recruitment.backend_app.services;

public interface DashboardService {
    Object buildApplicantDashboard(Long applicantId);
    Object buildRecruiterDashboard(Long recruiterId);
    Object buildAdminDashboard();
}
