package com.recruitment.backend_app.services;

import com.recruitment.backend_app.dtos.user.UserResponse;

public interface RecruiterProfileService {
    UserResponse createOrUpdateRecruiterProfile(Long userId, UserResponse req);
    UserResponse getRecruiterProfile(Long userId);
    void deleteRecruiter(Long userId);
}
