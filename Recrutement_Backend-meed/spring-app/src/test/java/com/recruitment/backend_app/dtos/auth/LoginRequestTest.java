package com.recruitment.backend_app.dtos.auth;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LoginRequestTest {

    private LoginRequest loginRequest;

    @BeforeEach
    void setUp() {
        loginRequest = new LoginRequest();
    }

    @Test
    void testGetEmailInitialValue() {
        assertNull(loginRequest.getEmail());
    }

    @Test
    void testSetEmailAndGetEmail() {
        String email = "test@example.com";
        loginRequest.setEmail(email);
        assertEquals(email, loginRequest.getEmail());
    }

    @Test
    void testSetEmailWithNull() {
        loginRequest.setEmail(null);
        assertNull(loginRequest.getEmail());
    }

    @Test
    void testSetEmailWithEmptyString() {
        String emptyEmail = "";
        loginRequest.setEmail(emptyEmail);
        assertEquals(emptyEmail, loginRequest.getEmail());
    }

    @Test
    void testGetPasswordInitialValue() {
        assertNull(loginRequest.getPassword());
    }

    @Test
    void testSetPasswordAndGetPassword() {
        String password = "password123";
        loginRequest.setPassword(password);
        assertEquals(password, loginRequest.getPassword());
    }

    @Test
    void testSetPasswordWithNull() {
        loginRequest.setPassword(null);
        assertNull(loginRequest.getPassword());
    }

    @Test
    void testSetPasswordWithEmptyString() {
        String emptyPassword = "";
        loginRequest.setPassword(emptyPassword);
        assertEquals(emptyPassword, loginRequest.getPassword());
    }

    @Test
    void testSetBothEmailAndPassword() {
        String email = "user@domain.com";
        String password = "securePassword";
        
        loginRequest.setEmail(email);
        loginRequest.setPassword(password);
        
        assertEquals(email, loginRequest.getEmail());
        assertEquals(password, loginRequest.getPassword());
    }
}