package com.recruitment.backend_app.model;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class UserTest {

    @Test
    void user_CanBeCreated() {
        User user = new User();
        user.setEmail("test@example.com");
        user.setFirstName("John");
        user.setLastName("Doe");
        user.setRole(User.Role.APPLICANT);

        assertThat(user.getEmail()).isEqualTo("test@example.com");
        assertThat(user.getFirstName()).isEqualTo("John");
        assertThat(user.getRole()).isEqualTo(User.Role.APPLICANT);
    }

    @Test
    void user_DefaultEnabled_IsTrue() {
        User user = new User();
        
        assertThat(user.isEnabled()).isTrue();
    }
}
