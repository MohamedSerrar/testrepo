package com.recruitment.backend_app.dtos.application;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ApplicationResponseTest {
    
    private ApplicationResponse applicationResponse;
    
    @BeforeEach
    void setUp() {
        applicationResponse = new ApplicationResponse();
    }
    
    @Test
    void testDefaultConstructor() {
        ApplicationResponse response = new ApplicationResponse();
        assertNull(response.getId());
        assertNull(response.getStatus());
    }
    
    @Test
    void testSetAndGetId() {
        Long id = 123L;
        applicationResponse.setId(id);
        assertEquals(id, applicationResponse.getId());
    }
    
    @Test
    void testSetAndGetIdWithNull() {
        applicationResponse.setId(null);
        assertNull(applicationResponse.getId());
    }
    
    @Test
    void testSetAndGetStatus() {
        String status = "APPROVED";
        applicationResponse.setStatus(status);
        assertEquals(status, applicationResponse.getStatus());
    }
    
    @Test
    void testSetAndGetStatusWithNull() {
        applicationResponse.setStatus(null);
        assertNull(applicationResponse.getStatus());
    }
    
    @Test
    void testSetAndGetStatusWithEmptyString() {
        String emptyStatus = "";
        applicationResponse.setStatus(emptyStatus);
        assertEquals(emptyStatus, applicationResponse.getStatus());
    }
    
    @Test
    void testSetAndGetStatusWithWhitespace() {
        String whitespaceStatus = "   ";
        applicationResponse.setStatus(whitespaceStatus);
        assertEquals(whitespaceStatus, applicationResponse.getStatus());
    }
}