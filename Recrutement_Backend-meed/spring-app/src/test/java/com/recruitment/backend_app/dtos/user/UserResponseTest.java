package com.recruitment.backend_app.dtos.user;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import static org.assertj.core.api.Assertions.assertThat;

class UserResponseTest {

    private UserResponse userResponse;

    @BeforeEach
    void setUp() {
        userResponse = new UserResponse();
    }

    @Test
    void getId_ShouldReturnNull_WhenNotSet() {
        assertThat(userResponse.getId()).isNull();
    }

    @Test
    void setId_ShouldSetId_WhenValidValue() {
        Long expectedId = 123L;
        
        userResponse.setId(expectedId);
        
        assertThat(userResponse.getId()).isEqualTo(expectedId);
    }

    @Test
    void setId_ShouldSetNull_WhenNullValue() {
        userResponse.setId(null);
        
        assertThat(userResponse.getId()).isNull();
    }

    @Test
    void getEmail_ShouldReturnNull_WhenNotSet() {
        assertThat(userResponse.getEmail()).isNull();
    }

    @Test
    void setEmail_ShouldSetEmail_WhenValidValue() {
        String expectedEmail = "test@example.com";
        
        userResponse.setEmail(expectedEmail);
        
        assertThat(userResponse.getEmail()).isEqualTo(expectedEmail);
    }

    @Test
    void setEmail_ShouldSetNull_WhenNullValue() {
        userResponse.setEmail(null);
        
        assertThat(userResponse.getEmail()).isNull();
    }

    @Test
    void getFullName_ShouldReturnNull_WhenNotSet() {
        assertThat(userResponse.getFullName()).isNull();
    }

    @Test
    void setFullName_ShouldSetFullName_WhenValidValue() {
        String expectedFullName = "John Doe";
        
        userResponse.setFullName(expectedFullName);
        
        assertThat(userResponse.getFullName()).isEqualTo(expectedFullName);
    }

    @Test
    void setFullName_ShouldSetNull_WhenNullValue() {
        userResponse.setFullName(null);
        
        assertThat(userResponse.getFullName()).isNull();
    }

    @Test
    void userResponse_ShouldHaveAllFieldsNull_WhenCreated() {
        UserResponse newUserResponse = new UserResponse();
        
        assertThat(newUserResponse.getId()).isNull();
        assertThat(newUserResponse.getEmail()).isNull();
        assertThat(newUserResponse.getFullName()).isNull();
    }
}