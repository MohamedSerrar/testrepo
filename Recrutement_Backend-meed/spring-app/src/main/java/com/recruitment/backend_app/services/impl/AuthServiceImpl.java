package com.recruitment.backend_app.services.impl;

import com.recruitment.backend_app.dtos.auth.AuthResponse;
import com.recruitment.backend_app.dtos.auth.LoginRequest;
import com.recruitment.backend_app.dtos.auth.RegisterRequest;
import com.recruitment.backend_app.Models.User;
import com.recruitment.backend_app.repositories.UserRepository;
import com.recruitment.backend_app.services.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public AuthResponse login(LoginRequest request) {
        // TODO: Implement JWT generation and authentication logic
        return new AuthResponse();
    }

    @Override
    public AuthResponse register(RegisterRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already in use");
        }
        
        User user = new User();
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        // Default role or from request if allowed
        user.setRole(User.UserRole.APPLICANT); 
        
        userRepository.save(user);
        
        // TODO: Generate token
        return new AuthResponse();
    }

    @Override
    public AuthResponse refresh(String refreshToken) {
        // TODO: Implement refresh logic
        return new AuthResponse();
    }
}
