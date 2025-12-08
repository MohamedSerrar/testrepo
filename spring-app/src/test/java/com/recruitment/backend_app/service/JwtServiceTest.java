package com.recruitment.backend_app.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class JwtServiceTest {

    private JwtService jwtService;

    @BeforeEach
    void setUp() {
        jwtService = new JwtService();
        // Using reflection to set values since @Value won't work in unit tests
        try {
            var secretField = JwtService.class.getDeclaredField("secretKey");
            secretField.setAccessible(true);
            secretField.set(jwtService, "mySecretKeyForJwtTokenGenerationMustBeLongEnough");
            
            var expirationField = JwtService.class.getDeclaredField("jwtExpiration");
            expirationField.setAccessible(true);
            expirationField.set(jwtService, 86400000L);
            
            var refreshField = JwtService.class.getDeclaredField("refreshExpiration");
            refreshField.setAccessible(true);
            refreshField.set(jwtService, 604800000L);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    void generateToken_CreatesValidToken() {
        String token = jwtService.generateToken("test@example.com");
        
        assertThat(token).isNotNull();
        assertThat(token).isNotEmpty();
    }

    @Test
    void extractEmail_ReturnsCorrectEmail() {
        String token = jwtService.generateToken("test@example.com");
        
        String email = jwtService.extractEmail(token);
        
        assertThat(email).isEqualTo("test@example.com");
    }

    @Test
    void isTokenValid_WithValidToken_ReturnsTrue() {
        String token = jwtService.generateToken("test@example.com");
        
        boolean isValid = jwtService.isTokenValid(token, "test@example.com");
        
        assertThat(isValid).isTrue();
    }

    @Test
    void isTokenValid_WithWrongEmail_ReturnsFalse() {
        String token = jwtService.generateToken("test@example.com");
        
        boolean isValid = jwtService.isTokenValid(token, "wrong@example.com");
        
        assertThat(isValid).isFalse();
    }

    @Test
    void generateRefreshToken_CreatesToken() {
        String token = jwtService.generateRefreshToken("test@example.com");
        
        assertThat(token).isNotNull();
        assertThat(token).isNotEmpty();
    }
}
