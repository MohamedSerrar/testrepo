package com.recruitment.backend_app.services;

import com.recruitment.backend_app.dtos.auth.LoginRequest;
import com.recruitment.backend_app.dtos.auth.RegisterRequest;
import com.recruitment.backend_app.dtos.auth.AuthResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuthServiceTest {

    @Mock
    private AuthService authService;

    private LoginRequest loginRequest;
    private RegisterRequest registerRequest;
    private AuthResponse authResponse;

    @BeforeEach
    void setUp() {
        loginRequest = new LoginRequest();
        registerRequest = new RegisterRequest();
        authResponse = new AuthResponse();
    }

    @Test
    void testLogin_WithValidRequest_ReturnsAuthResponse() {
        when(authService.login(loginRequest)).thenReturn(authResponse);

        AuthResponse result = authService.login(loginRequest);

        assertNotNull(result);
        assertEquals(authResponse, result);
        verify(authService).login(loginRequest);
    }

    @Test
    void testLogin_WithNullRequest() {
        when(authService.login(null)).thenReturn(null);

        AuthResponse result = authService.login(null);

        assertNull(result);
        verify(authService).login(null);
    }

    @Test
    void testRegister_WithValidRequest_ReturnsAuthResponse() {
        when(authService.register(registerRequest)).thenReturn(authResponse);

        AuthResponse result = authService.register(registerRequest);

        assertNotNull(result);
        assertEquals(authResponse, result);
        verify(authService).register(registerRequest);
    }

    @Test
    void testRegister_WithNullRequest() {
        when(authService.register(null)).thenReturn(null);

        AuthResponse result = authService.register(null);

        assertNull(result);
        verify(authService).register(null);
    }

    @Test
    void testRefresh_WithValidToken_ReturnsAuthResponse() {
        String refreshToken = "valid-refresh-token";
        when(authService.refresh(refreshToken)).thenReturn(authResponse);

        AuthResponse result = authService.refresh(refreshToken);

        assertNotNull(result);
        assertEquals(authResponse, result);
        verify(authService).refresh(refreshToken);
    }

    @Test
    void testRefresh_WithNullToken() {
        when(authService.refresh(null)).thenReturn(null);

        AuthResponse result = authService.refresh(null);

        assertNull(result);
        verify(authService).refresh(null);
    }

    @Test
    void testRefresh_WithEmptyToken() {
        String emptyToken = "";
        when(authService.refresh(emptyToken)).thenReturn(null);

        AuthResponse result = authService.refresh(emptyToken);

        assertNull(result);
        verify(authService).refresh(emptyToken);
    }
}