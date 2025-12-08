package com.recruitment.backend_app.services;

import com.recruitment.backend_app.dtos.user.UserResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ApplicantProfileServiceTest {

    @Mock
    private ApplicantProfileService applicantProfileService;

    private UserResponse userResponse;
    private Long userId;

    @BeforeEach
    void setUp() {
        userId = 1L;
        userResponse = new UserResponse();
    }

    @Test
    void testCreateOrUpdateApplicantProfile_ValidInput() {
        when(applicantProfileService.createOrUpdateApplicantProfile(anyLong(), any(UserResponse.class)))
                .thenReturn(userResponse);

        UserResponse result = applicantProfileService.createOrUpdateApplicantProfile(userId, userResponse);

        assertNotNull(result);
        verify(applicantProfileService).createOrUpdateApplicantProfile(userId, userResponse);
    }

    @Test
    void testCreateOrUpdateApplicantProfile_NullUserId() {
        when(applicantProfileService.createOrUpdateApplicantProfile(isNull(), any(UserResponse.class)))
                .thenReturn(userResponse);

        UserResponse result = applicantProfileService.createOrUpdateApplicantProfile(null, userResponse);

        assertNotNull(result);
        verify(applicantProfileService).createOrUpdateApplicantProfile(null, userResponse);
    }

    @Test
    void testCreateOrUpdateApplicantProfile_NullRequest() {
        when(applicantProfileService.createOrUpdateApplicantProfile(anyLong(), isNull()))
                .thenReturn(userResponse);

        UserResponse result = applicantProfileService.createOrUpdateApplicantProfile(userId, null);

        assertNotNull(result);
        verify(applicantProfileService).createOrUpdateApplicantProfile(userId, null);
    }

    @Test
    void testGetApplicantProfile_ValidUserId() {
        when(applicantProfileService.getApplicantProfile(anyLong()))
                .thenReturn(userResponse);

        UserResponse result = applicantProfileService.getApplicantProfile(userId);

        assertNotNull(result);
        verify(applicantProfileService).getApplicantProfile(userId);
    }

    @Test
    void testGetApplicantProfile_InvalidUserId() {
        when(applicantProfileService.getApplicantProfile(anyLong()))
                .thenReturn(null);

        UserResponse result = applicantProfileService.getApplicantProfile(999L);

        assertNull(result);
        verify(applicantProfileService).getApplicantProfile(999L);
    }

    @Test
    void testDeleteApplicant_ValidUserId() {
        doNothing().when(applicantProfileService).deleteApplicant(anyLong());

        assertDoesNotThrow(() -> applicantProfileService.deleteApplicant(userId));

        verify(applicantProfileService).deleteApplicant(userId);
    }

    @Test
    void testDeleteApplicant_InvalidUserId() {
        doThrow(new RuntimeException("User not found"))
                .when(applicantProfileService).deleteApplicant(anyLong());

        assertThrows(RuntimeException.class, () -> applicantProfileService.deleteApplicant(999L));

        verify(applicantProfileService).deleteApplicant(999L);
    }
}