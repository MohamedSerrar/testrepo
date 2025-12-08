package com.recruitment.backend_app.dtos.auth;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AuthResponseTest {

    private AuthResponse authResponse;

    @BeforeEach
    void setUp() {
        authResponse = new AuthResponse();
    }

    @Test
    void getAccessToken_ShouldReturnNullInitially() {
        assertNull(authResponse.getAccessToken());
    }

    @Test
    void getAccessToken_ShouldReturnSetValue() {
        String expectedToken = "sample-access-token";
        authResponse.setAccessToken(expectedToken);
        
        assertEquals(expectedToken, authResponse.getAccessToken());
    }

    @Test
    void setAccessToken_ShouldSetNullValue() {
        authResponse.setAccessToken(null);
        
        assertNull(authResponse.getAccessToken());
    }

    @Test
    void setAccessToken_ShouldSetEmptyString() {
        authResponse.setAccessToken("");
        
        assertEquals("", authResponse.getAccessToken());
    }

    @Test
    void setAccessToken_ShouldSetNormalValue() {
        String token = "valid-access-token";
        authResponse.setAccessToken(token);
        
        assertEquals(token, authResponse.getAccessToken());
    }

    @Test
    void getRefreshToken_ShouldReturnNullInitially() {
        assertNull(authResponse.getRefreshToken());
    }

    @Test
    void getRefreshToken_ShouldReturnSetValue() {
        String expectedToken = "sample-refresh-token";
        authResponse.setRefreshToken(expectedToken);
        
        assertEquals(expectedToken, authResponse.getRefreshToken());
    }

    @Test
    void setRefreshToken_ShouldSetNullValue() {
        authResponse.setRefreshToken(null);
        
        assertNull(authResponse.getRefreshToken());
    }

    @Test
    void setRefreshToken_ShouldSetEmptyString() {
        authResponse.setRefreshToken("");
        
        assertEquals("", authResponse.getRefreshToken());
    }

    @Test
    void setRefreshToken_ShouldSetNormalValue() {
        String token = "valid-refresh-token";
        authResponse.setRefreshToken(token);
        
        assertEquals(token, authResponse.getRefreshToken());
    }

    @Test
    void bothTokens_ShouldWorkIndependently() {
        String accessToken = "access-token-123";
        String refreshToken = "refresh-token-456";
        
        authResponse.setAccessToken(accessToken);
        authResponse.setRefreshToken(refreshToken);
        
        assertEquals(accessToken, authResponse.getAccessToken());
        assertEquals(refreshToken, authResponse.getRefreshToken());
    }
}