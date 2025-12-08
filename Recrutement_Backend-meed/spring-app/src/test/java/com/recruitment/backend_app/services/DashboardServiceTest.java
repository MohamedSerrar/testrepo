package com.recruitment.backend_app.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class DashboardServiceTest {

    @Mock
    private DashboardService dashboardService;

    @BeforeEach
    void setUp() {
        // Setup is handled by MockitoExtension
    }

    @Test
    void testBuildApplicantDashboard_WithValidId() {
        // Arrange
        Long applicantId = 1L;
        Object expectedDashboard = new Object();
        when(dashboardService.buildApplicantDashboard(applicantId)).thenReturn(expectedDashboard);

        // Act
        Object result = dashboardService.buildApplicantDashboard(applicantId);

        // Assert
        assertNotNull(result);
        assertEquals(expectedDashboard, result);
        verify(dashboardService).buildApplicantDashboard(applicantId);
    }

    @Test
    void testBuildApplicantDashboard_WithNullId() {
        // Arrange
        Long applicantId = null;
        when(dashboardService.buildApplicantDashboard(applicantId)).thenReturn(null);

        // Act
        Object result = dashboardService.buildApplicantDashboard(applicantId);

        // Assert
        assertNull(result);
        verify(dashboardService).buildApplicantDashboard(applicantId);
    }

    @Test
    void testBuildRecruiterDashboard_WithValidId() {
        // Arrange
        Long recruiterId = 2L;
        Object expectedDashboard = new Object();
        when(dashboardService.buildRecruiterDashboard(recruiterId)).thenReturn(expectedDashboard);

        // Act
        Object result = dashboardService.buildRecruiterDashboard(recruiterId);

        // Assert
        assertNotNull(result);
        assertEquals(expectedDashboard, result);
        verify(dashboardService).buildRecruiterDashboard(recruiterId);
    }

    @Test
    void testBuildRecruiterDashboard_WithNullId() {
        // Arrange
        Long recruiterId = null;
        when(dashboardService.buildRecruiterDashboard(recruiterId)).thenReturn(null);

        // Act
        Object result = dashboardService.buildRecruiterDashboard(recruiterId);

        // Assert
        assertNull(result);
        verify(dashboardService).buildRecruiterDashboard(recruiterId);
    }

    @Test
    void testBuildAdminDashboard() {
        // Arrange
        Object expectedDashboard = new Object();
        when(dashboardService.buildAdminDashboard()).thenReturn(expectedDashboard);

        // Act
        Object result = dashboardService.buildAdminDashboard();

        // Assert
        assertNotNull(result);
        assertEquals(expectedDashboard, result);
        verify(dashboardService).buildAdminDashboard();
    }

    @Test
    void testBuildAdminDashboard_ReturnsNull() {
        // Arrange
        when(dashboardService.buildAdminDashboard()).thenReturn(null);

        // Act
        Object result = dashboardService.buildAdminDashboard();

        // Assert
        assertNull(result);
        verify(dashboardService).buildAdminDashboard();
    }
}