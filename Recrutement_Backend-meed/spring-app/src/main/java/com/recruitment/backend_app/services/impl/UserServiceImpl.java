package com.recruitment.backend_app.services.impl;

import com.recruitment.backend_app.services.UserService;
import com.recruitment.backend_app.dtos.auth.RegisterRequest;
import com.recruitment.backend_app.dtos.user.UserResponse;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class UserServiceImpl implements UserService {

    @Override
    public UserResponse createUser(RegisterRequest request) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @Override
    public UserResponse getById(Long id) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @Override
    public UserResponse updateProfile(Long id, UserResponse update) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @Override
    public void deleteUser(Long id) {
        throw new UnsupportedOperationException("Not implemented yet");
    }
}
