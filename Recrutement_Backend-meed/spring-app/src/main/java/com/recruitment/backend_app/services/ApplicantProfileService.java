package com.recruitment.backend_app.services;

import com.recruitment.backend_app.dtos.user.UserResponse;

public interface ApplicantProfileService {
    UserResponse createOrUpdateApplicantProfile(Long userId, UserResponse req);
    UserResponse getApplicantProfile(Long userId);
    void deleteApplicant(Long userId);
}
