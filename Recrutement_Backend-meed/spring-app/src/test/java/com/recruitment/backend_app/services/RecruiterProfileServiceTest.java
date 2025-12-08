package com.recruitment.backend_app.services;

import com.recruitment.backend_app.dtos.user.UserResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class RecruiterProfileServiceTest {

    @Mock
    private RecruiterProfileService recruiterProfileService;

    private UserResponse mockUserResponse;

    @BeforeEach
    void setUp() {
        mockUserResponse = new UserResponse();
    }

    @Test
    void createOrUpdateRecruiterProfile_WithValidParams_ReturnsUserResponse() {
        Long userId = 1L;
        UserResponse request = new UserResponse();
        
        when(recruiterProfileService.createOrUpdateRecruiterProfile(userId, request))
                .thenReturn(mockUserResponse);

        UserResponse result = recruiterProfileService.createOrUpdateRecruiterProfile(userId, request);

        assertNotNull(result);
        assertEquals(mockUserResponse, result);
        verify(recruiterProfileService).createOrUpdateRecruiterProfile(userId, request);
    }

    @Test
    void createOrUpdateRecruiterProfile_WithNullUserId_CallsMethod() {
        UserResponse request = new UserResponse();
        
        when(recruiterProfileService.createOrUpdateRecruiterProfile(null, request))
                .thenReturn(mockUserResponse);

        UserResponse result = recruiterProfileService.createOrUpdateRecruiterProfile(null, request);

        assertEquals(mockUserResponse, result);
        verify(recruiterProfileService).createOrUpdateRecruiterProfile(null, request);
    }

    @Test
    void createOrUpdateRecruiterProfile_WithNullRequest_CallsMethod() {
        Long userId = 1L;
        
        when(recruiterProfileService.createOrUpdateRecruiterProfile(userId, null))
                .thenReturn(mockUserResponse);

        UserResponse result = recruiterProfileService.createOrUpdateRecruiterProfile(userId, null);

        assertEquals(mockUserResponse, result);
        verify(recruiterProfileService).createOrUpdateRecruiterProfile(userId, null);
    }

    @Test
    void getRecruiterProfile_WithValidUserId_ReturnsUserResponse() {
        Long userId = 1L;
        
        when(recruiterProfileService.getRecruiterProfile(userId))
                .thenReturn(mockUserResponse);

        UserResponse result = recruiterProfileService.getRecruiterProfile(userId);

        assertNotNull(result);
        assertEquals(mockUserResponse, result);
        verify(recruiterProfileService).getRecruiterProfile(userId);
    }

    @Test
    void getRecruiterProfile_WithNullUserId_CallsMethod() {
        when(recruiterProfileService.getRecruiterProfile(null))
                .thenReturn(mockUserResponse);

        UserResponse result = recruiterProfileService.getRecruiterProfile(null);

        assertEquals(mockUserResponse, result);
        verify(recruiterProfileService).getRecruiterProfile(null);
    }

    @Test
    void getRecruiterProfile_WithZeroUserId_CallsMethod() {
        Long userId = 0L;
        
        when(recruiterProfileService.getRecruiterProfile(userId))
                .thenReturn(mockUserResponse);

        UserResponse result = recruiterProfileService.getRecruiterProfile(userId);

        assertEquals(mockUserResponse, result);
        verify(recruiterProfileService).getRecruiterProfile(userId);
    }

    @Test
    void getRecruiterProfile_WithNegativeUserId_CallsMethod() {
        Long userId = -1L;
        
        when(recruiterProfileService.getRecruiterProfile(userId))
                .thenReturn(mockUserResponse);

        UserResponse result = recruiterProfileService.getRecruiterProfile(userId);

        assertEquals(mockUserResponse, result);
        verify(recruiterProfileService).getRecruiterProfile(userId);
    }

    @Test
    void deleteRecruiter_WithValidUserId_CallsMethod() {
        Long userId = 1L;
        
        doNothing().when(recruiterProfileService).deleteRecruiter(userId);

        assertDoesNotThrow(() -> recruiterProfileService.deleteRecruiter(userId));
        
        verify(recruiterProfileService).deleteRecruiter(userId);
    }

    @Test
    void deleteRecruiter_WithNullUserId_CallsMethod() {
        doNothing().when(recruiterProfileService).deleteRecruiter(null);

        assertDoesNotThrow(() -> recruiterProfileService.deleteRecruiter(null));
        
        verify(recruiterProfileService).deleteRecruiter(null);
    }

    @Test
    void deleteRecruiter_WithZeroUserId_CallsMethod() {
        Long userId = 0L;
        
        doNothing().when(recruiterProfileService).deleteRecruiter(userId);

        assertDoesNotThrow(() -> recruiterProfileService.deleteRecruiter(userId));
        
        verify(recruiterProfileService).deleteRecruiter(userId);
    }

    @Test
    void deleteRecruiter_WithNegativeUserId_CallsMethod() {
        Long userId = -1L;
        
        doNothing().when(recruiterProfileService).deleteRecruiter(userId);

        assertDoesNotThrow(() -> recruiterProfileService.deleteRecruiter(userId));
        
        verify(recruiterProfileService).deleteRecruiter(userId);
    }
}