package com.recruitment.backend_app.services.impl;

import com.recruitment.backend_app.dtos.auth.RegisterRequest;
import com.recruitment.backend_app.dtos.user.UserResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

@ExtendWith(MockitoExtension.class)
class UserServiceImplTest {

    @InjectMocks
    private UserServiceImpl userService;

    @BeforeEach
    void setUp() {
        userService = new UserServiceImpl();
    }

    @Test
    void createUser_ShouldThrowUnsupportedOperationException() {
        RegisterRequest request = new RegisterRequest();
        
        assertThatThrownBy(() -> userService.createUser(request))
                .isInstanceOf(UnsupportedOperationException.class)
                .hasMessage("Not implemented yet");
    }

    @Test
    void createUser_WithNullRequest_ShouldThrowUnsupportedOperationException() {
        assertThatThrownBy(() -> userService.createUser(null))
                .isInstanceOf(UnsupportedOperationException.class)
                .hasMessage("Not implemented yet");
    }

    @Test
    void getById_ShouldThrowUnsupportedOperationException() {
        Long id = 1L;
        
        assertThatThrownBy(() -> userService.getById(id))
                .isInstanceOf(UnsupportedOperationException.class)
                .hasMessage("Not implemented yet");
    }

    @Test
    void getById_WithNullId_ShouldThrowUnsupportedOperationException() {
        assertThatThrownBy(() -> userService.getById(null))
                .isInstanceOf(UnsupportedOperationException.class)
                .hasMessage("Not implemented yet");
    }

    @Test
    void updateProfile_ShouldThrowUnsupportedOperationException() {
        Long id = 1L;
        UserResponse update = new UserResponse();
        
        assertThatThrownBy(() -> userService.updateProfile(id, update))
                .isInstanceOf(UnsupportedOperationException.class)
                .hasMessage("Not implemented yet");
    }

    @Test
    void updateProfile_WithNullParameters_ShouldThrowUnsupportedOperationException() {
        assertThatThrownBy(() -> userService.updateProfile(null, null))
                .isInstanceOf(UnsupportedOperationException.class)
                .hasMessage("Not implemented yet");
    }

    @Test
    void updateProfile_WithNullId_ShouldThrowUnsupportedOperationException() {
        UserResponse update = new UserResponse();
        
        assertThatThrownBy(() -> userService.updateProfile(null, update))
                .isInstanceOf(UnsupportedOperationException.class)
                .hasMessage("Not implemented yet");
    }

    @Test
    void updateProfile_WithNullUpdate_ShouldThrowUnsupportedOperationException() {
        Long id = 1L;
        
        assertThatThrownBy(() -> userService.updateProfile(id, null))
                .isInstanceOf(UnsupportedOperationException.class)
                .hasMessage("Not implemented yet");
    }

    @Test
    void deleteUser_ShouldThrowUnsupportedOperationException() {
        Long id = 1L;
        
        assertThatThrownBy(() -> userService.deleteUser(id))
                .isInstanceOf(UnsupportedOperationException.class)
                .hasMessage("Not implemented yet");
    }

    @Test
    void deleteUser_WithNullId_ShouldThrowUnsupportedOperationException() {
        assertThatThrownBy(() -> userService.deleteUser(null))
                .isInstanceOf(UnsupportedOperationException.class)
                .hasMessage("Not implemented yet");
    }
}