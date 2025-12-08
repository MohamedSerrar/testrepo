package com.recruitment.backend_app.dtos.auth;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

class RegisterRequestTest {

    private RegisterRequest registerRequest;

    @BeforeEach
    void setUp() {
        registerRequest = new RegisterRequest();
    }

    @Test
    void testGetEmailWhenNull() {
        assertNull(registerRequest.getEmail());
    }

    @Test
    void testSetEmailAndGetEmail() {
        String email = "test@example.com";
        registerRequest.setEmail(email);
        assertEquals(email, registerRequest.getEmail());
    }

    @Test
    void testSetEmailWithNull() {
        registerRequest.setEmail(null);
        assertNull(registerRequest.getEmail());
    }

    @Test
    void testSetEmailWithEmptyString() {
        registerRequest.setEmail("");
        assertEquals("", registerRequest.getEmail());
    }

    @Test
    void testGetPasswordWhenNull() {
        assertNull(registerRequest.getPassword());
    }

    @Test
    void testSetPasswordAndGetPassword() {
        String password = "password123";
        registerRequest.setPassword(password);
        assertEquals(password, registerRequest.getPassword());
    }

    @Test
    void testSetPasswordWithNull() {
        registerRequest.setPassword(null);
        assertNull(registerRequest.getPassword());
    }

    @Test
    void testSetPasswordWithEmptyString() {
        registerRequest.setPassword("");
        assertEquals("", registerRequest.getPassword());
    }

    @Test
    void testGetFullNameWhenNull() {
        assertNull(registerRequest.getFullName());
    }

    @Test
    void testSetFullNameAndGetFullName() {
        String fullName = "John Doe";
        registerRequest.setFullName(fullName);
        assertEquals(fullName, registerRequest.getFullName());
    }

    @Test
    void testSetFullNameWithNull() {
        registerRequest.setFullName(null);
        assertNull(registerRequest.getFullName());
    }

    @Test
    void testSetFullNameWithEmptyString() {
        registerRequest.setFullName("");
        assertEquals("", registerRequest.getFullName());
    }

    @Test
    void testAllFieldsTogether() {
        String email = "user@test.com";
        String password = "securePass";
        String fullName = "Jane Smith";

        registerRequest.setEmail(email);
        registerRequest.setPassword(password);
        registerRequest.setFullName(fullName);

        assertEquals(email, registerRequest.getEmail());
        assertEquals(password, registerRequest.getPassword());
        assertEquals(fullName, registerRequest.getFullName());
    }
}