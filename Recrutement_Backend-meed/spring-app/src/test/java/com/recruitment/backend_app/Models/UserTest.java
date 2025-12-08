package com.recruitment.backend_app.Models;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;

import java.time.LocalDateTime;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class UserTest {

    private Validator validator;
    private User user;

    @BeforeEach
    void setUp() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
        user = new User();
    }

    @Test
    @DisplayName("Should create user with default values")
    void shouldCreateUserWithDefaultValues() {
        assertNotNull(user);
        assertTrue(user.getIsActive());
    }

    @Test
    @DisplayName("Should set and get id")
    void shouldSetAndGetId() {
        Long expectedId = 1L;
        user.setId(expectedId);
        assertEquals(expectedId, user.getId());
    }

    @Test
    @DisplayName("Should set and get email")
    void shouldSetAndGetEmail() {
        String expectedEmail = "test@example.com";
        user.setEmail(expectedEmail);
        assertEquals(expectedEmail, user.getEmail());
    }

    @Test
    @DisplayName("Should set and get password")
    void shouldSetAndGetPassword() {
        String expectedPassword = "password123";
        user.setPassword(expectedPassword);
        assertEquals(expectedPassword, user.getPassword());
    }

    @Test
    @DisplayName("Should set and get role")
    void shouldSetAndGetRole() {
        User.UserRole expectedRole = User.UserRole.RECRUITER;
        user.setRole(expectedRole);
        assertEquals(expectedRole, user.getRole());
    }

    @Test
    @DisplayName("Should set and get isActive")
    void shouldSetAndGetIsActive() {
        user.setIsActive(false);
        assertFalse(user.getIsActive());
    }

    @Test
    @DisplayName("Should set and get createdAt")
    void shouldSetAndGetCreatedAt() {
        LocalDateTime expectedTime = LocalDateTime.now();
        user.setCreatedAt(expectedTime);
        assertEquals(expectedTime, user.getCreatedAt());
    }

    @Test
    @DisplayName("Should set and get updatedAt")
    void shouldSetAndGetUpdatedAt() {
        LocalDateTime expectedTime = LocalDateTime.now();
        user.setUpdatedAt(expectedTime);
        assertEquals(expectedTime, user.getUpdatedAt());
    }

//     @Test
//     @DisplayName("Should set and get recruiterProfile")
//     void shouldSetAndGetRecruiterProfile() {
//         RecruiterProfile profile = new RecruiterProfile();
//         user.setRecruiterProfile(profile);
//         assertEquals(profile, user.getRecruiterProfile());
//     }

//     @Test
//     @DisplayName("Should set and get applicantProfile")
//     void shouldSetAndGetApplicantProfile() {
//         ApplicantProfile profile = new ApplicantProfile();
//         user.setApplicantProfile(profile);
//         assertEquals(profile, user.getApplicantProfile());
//     }

    @Test
    @DisplayName("Should test UserRole enum values")
    void shouldTestUserRoleEnumValues() {
        User.UserRole[] roles = User.UserRole.values();
        assertEquals(2, roles.length);
        assertEquals(User.UserRole.RECRUITER, User.UserRole.valueOf("RECRUITER"));
        assertEquals(User.UserRole.APPLICANT, User.UserRole.valueOf("APPLICANT"));
    }

    @Test
    @DisplayName("Should test equals method with same id")
    void shouldTestEqualsWithSameId() {
        User user1 = new User();
        user1.setId(1L);
        user1.setEmail("test1@example.com");

        User user2 = new User();
        user2.setId(1L);
        user2.setEmail("test2@example.com");

        assertEquals(user1, user2);
    }

    @Test
    @DisplayName("Should test equals method with different id")
    void shouldTestEqualsWithDifferentId() {
        User user1 = new User();
        user1.setId(1L);

        User user2 = new User();
        user2.setId(2L);

        assertNotEquals(user1, user2);
    }

    @Test
    @DisplayName("Should test equals method with null id")
    void shouldTestEqualsWithNullId() {
        User user1 = new User();
        User user2 = new User();

        assertEquals(user1, user2);
    }

    @Test
    @DisplayName("Should test equals method with null object")
    void shouldTestEqualsWithNullObject() {
        User user1 = new User();
        user1.setId(1L);

        assertNotEquals(user1, null);
    }

    @Test
    @DisplayName("Should test equals method with different class")
    void shouldTestEqualsWithDifferentClass() {
        User user1 = new User();
        user1.setId(1L);

        assertNotEquals(user1, "string");
    }

    @Test
    @DisplayName("Should test hashCode consistency")
    void shouldTestHashCodeConsistency() {
        User user1 = new User();
        user1.setId(1L);

        User user2 = new User();
        user2.setId(1L);

        assertEquals(user1.hashCode(), user2.hashCode());
    }

    @Test
    @DisplayName("Should test hashCode with null id")
    void shouldTestHashCodeWithNullId() {
        User user1 = new User();
        User user2 = new User();

        assertEquals(user1.hashCode(), user2.hashCode());
    }

    @Test
    @DisplayName("Should test toString method")
    void shouldTestToStringMethod() {
        user.setId(1L);
        user.setEmail("test@example.com");
        user.setRole(User.UserRole.RECRUITER);

        String toString = user.toString();
        assertNotNull(toString);
        assertTrue(toString.contains("User"));
    }

    @Test
    @DisplayName("Should create user with all fields")
    void shouldCreateUserWithAllFields() {
        LocalDateTime now = LocalDateTime.now();
        
        user.setId(1L);
        user.setEmail("test@example.com");
        user.setPassword("password123");
        user.setRole(User.UserRole.RECRUITER);
        user.setIsActive(true);
        user.setCreatedAt(now);
        user.setUpdatedAt(now);

        assertEquals(1L, user.getId());
        assertEquals("test@example.com", user.getEmail());
        assertEquals("password123", user.getPassword());
        assertEquals(User.UserRole.RECRUITER, user.getRole());
        assertTrue(user.getIsActive());
        assertEquals(now, user.getCreatedAt());
        assertEquals(now, user.getUpdatedAt());
    }

    static class RecruiterProfile {
        // Mock class for testing
    }

    static class ApplicantProfile {
        // Mock class for testing
    }
}