package com.recruitment.backend_app.services;

import com.recruitment.backend_app.dtos.auth.RegisterRequest;
import com.recruitment.backend_app.dtos.auth.AuthResponse;
import com.recruitment.backend_app.dtos.user.UserResponse;

public interface UserService {
    UserResponse createUser(RegisterRequest request);
    UserResponse getById(Long id);
    UserResponse updateProfile(Long id, UserResponse update);
    void deleteUser(Long id);
}
