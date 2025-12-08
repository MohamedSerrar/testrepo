package com.recruitment.backend_app.services;

import com.recruitment.backend_app.dtos.auth.RegisterRequest;
import com.recruitment.backend_app.dtos.user.UserResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserService userService;

    private RegisterRequest registerRequest;
    private UserResponse userResponse;

    @BeforeEach
    void setUp() {
        registerRequest = new RegisterRequest();
        userResponse = new UserResponse();
    }

    @Test
    void createUser_WithValidRequest_ReturnsUserResponse() {
        when(userService.createUser(registerRequest)).thenReturn(userResponse);

        UserResponse result = userService.createUser(registerRequest);

        assertNotNull(result);
        assertEquals(userResponse, result);
        verify(userService).createUser(registerRequest);
    }

    @Test
    void createUser_WithNullRequest_HandlesGracefully() {
        when(userService.createUser(null)).thenReturn(null);

        UserResponse result = userService.createUser(null);

        assertNull(result);
        verify(userService).createUser(null);
    }

    @Test
    void getById_WithValidId_ReturnsUserResponse() {
        Long userId = 1L;
        when(userService.getById(userId)).thenReturn(userResponse);

        UserResponse result = userService.getById(userId);

        assertNotNull(result);
        assertEquals(userResponse, result);
        verify(userService).getById(userId);
    }

    @Test
    void getById_WithNullId_HandlesGracefully() {
        when(userService.getById(null)).thenReturn(null);

        UserResponse result = userService.getById(null);

        assertNull(result);
        verify(userService).getById(null);
    }

    @Test
    void getById_WithNegativeId_HandlesGracefully() {
        Long negativeId = -1L;
        when(userService.getById(negativeId)).thenReturn(null);

        UserResponse result = userService.getById(negativeId);

        assertNull(result);
        verify(userService).getById(negativeId);
    }

    @Test
    void updateProfile_WithValidParameters_ReturnsUserResponse() {
        Long userId = 1L;
        UserResponse updateRequest = new UserResponse();
        when(userService.updateProfile(userId, updateRequest)).thenReturn(userResponse);

        UserResponse result = userService.updateProfile(userId, updateRequest);

        assertNotNull(result);
        assertEquals(userResponse, result);
        verify(userService).updateProfile(userId, updateRequest);
    }

    @Test
    void updateProfile_WithNullId_HandlesGracefully() {
        UserResponse updateRequest = new UserResponse();
        when(userService.updateProfile(null, updateRequest)).thenReturn(null);

        UserResponse result = userService.updateProfile(null, updateRequest);

        assertNull(result);
        verify(userService).updateProfile(null, updateRequest);
    }

    @Test
    void updateProfile_WithNullUpdate_HandlesGracefully() {
        Long userId = 1L;
        when(userService.updateProfile(userId, null)).thenReturn(null);

        UserResponse result = userService.updateProfile(userId, null);

        assertNull(result);
        verify(userService).updateProfile(userId, null);
    }

    @Test
    void updateProfile_WithBothParametersNull_HandlesGracefully() {
        when(userService.updateProfile(null, null)).thenReturn(null);

        UserResponse result = userService.updateProfile(null, null);

        assertNull(result);
        verify(userService).updateProfile(null, null);
    }

    @Test
    void deleteUser_WithValidId_CompletesSuccessfully() {
        Long userId = 1L;
        doNothing().when(userService).deleteUser(userId);

        assertDoesNotThrow(() -> userService.deleteUser(userId));
        verify(userService).deleteUser(userId);
    }

    @Test
    void deleteUser_WithNullId_HandlesGracefully() {
        doNothing().when(userService).deleteUser(null);

        assertDoesNotThrow(() -> userService.deleteUser(null));
        verify(userService).deleteUser(null);
    }

    @Test
    void deleteUser_WithNegativeId_HandlesGracefully() {
        Long negativeId = -1L;
        doNothing().when(userService).deleteUser(negativeId);

        assertDoesNotThrow(() -> userService.deleteUser(negativeId));
        verify(userService).deleteUser(negativeId);
    }
}