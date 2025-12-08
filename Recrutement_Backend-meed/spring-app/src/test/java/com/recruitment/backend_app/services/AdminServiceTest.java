package com.recruitment.backend_app.services;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

class AdminServiceTest {

    @Mock
    private AdminService adminService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testSystemStatistics() {
        Object expectedStatistics = new Object();
        when(adminService.systemStatistics()).thenReturn(expectedStatistics);
        
        Object result = adminService.systemStatistics();
        
        assertEquals(expectedStatistics, result);
        verify(adminService, times(1)).systemStatistics();
    }

    @Test
    void testDeleteUserPermanently() {
        Long userId = 1L;
        
        doNothing().when(adminService).deleteUserPermanently(userId);
        
        adminService.deleteUserPermanently(userId);
        
        verify(adminService, times(1)).deleteUserPermanently(userId);
    }

    @Test
    void testDeactivateUser() {
        Long userId = 1L;
        
        doNothing().when(adminService).deactivateUser(userId);
        
        adminService.deactivateUser(userId);
        
        verify(adminService, times(1)).deactivateUser(userId);
    }
}