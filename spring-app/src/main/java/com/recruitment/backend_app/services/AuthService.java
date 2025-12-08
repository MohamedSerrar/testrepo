package com.recruitment.backend_app.services;

import com.recruitment.backend_app.dtos.auth.LoginRequest;
import com.recruitment.backend_app.dtos.auth.RegisterRequest;
import com.recruitment.backend_app.dtos.auth.AuthResponse;

public interface AuthService {
    AuthResponse login(LoginRequest request);
    AuthResponse register(RegisterRequest request);
    AuthResponse refresh(String refreshToken);
}
