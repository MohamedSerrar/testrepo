package com.recruitment.backend_app.services.impl;

import com.recruitment.backend_app.Models.User;
import com.recruitment.backend_app.dtos.auth.AuthResponse;
import com.recruitment.backend_app.dtos.auth.LoginRequest;
import com.recruitment.backend_app.dtos.auth.RegisterRequest;
import com.recruitment.backend_app.repositories.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AuthServiceImplTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private AuthServiceImpl authService;

    private LoginRequest loginRequest;
    private RegisterRequest registerRequest;

    @BeforeEach
    void setUp() {
        loginRequest = new LoginRequest();
        registerRequest = new RegisterRequest();
        registerRequest.setEmail("test@example.com");
        registerRequest.setPassword("password123");
    }

    @Test
    void login_ShouldReturnAuthResponse() {
        AuthResponse response = authService.login(loginRequest);

        assertThat(response).isNotNull();
    }

    @Test
    void register_WhenEmailAlreadyExists_ShouldThrowRuntimeException() {
        when(userRepository.existsByEmail(registerRequest.getEmail())).thenReturn(true);

        assertThatThrownBy(() -> authService.register(registerRequest))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("Email already in use");
    }

    @Test
    void register_WhenEmailDoesNotExist_ShouldCreateUserAndReturnAuthResponse() {
        when(userRepository.existsByEmail(registerRequest.getEmail())).thenReturn(false);
        when(passwordEncoder.encode(registerRequest.getPassword())).thenReturn("encodedPassword");

        AuthResponse response = authService.register(registerRequest);

        assertThat(response).isNotNull();
        verify(userRepository).existsByEmail(registerRequest.getEmail());
        verify(passwordEncoder).encode(registerRequest.getPassword());
        verify(userRepository).save(any(User.class));
    }

    @Test
    void refresh_ShouldReturnAuthResponse() {
        String refreshToken = "refresh-token";

        AuthResponse response = authService.refresh(refreshToken);

        assertThat(response).isNotNull();
    }
}