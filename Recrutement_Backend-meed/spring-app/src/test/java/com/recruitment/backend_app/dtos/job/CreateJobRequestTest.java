package com.recruitment.backend_app.dtos.job;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

class CreateJobRequestTest {

    private CreateJobRequest createJobRequest;

    @BeforeEach
    void setUp() {
        createJobRequest = new CreateJobRequest();
    }

    @Test
    void testDefaultConstructor() {
        assertNull(createJobRequest.getTitle());
        assertNull(createJobRequest.getDescription());
    }

    @Test
    void testSetTitleAndGetTitle() {
        String title = "Software Engineer";
        createJobRequest.setTitle(title);
        assertEquals(title, createJobRequest.getTitle());
    }

    @Test
    void testSetTitleWithNull() {
        createJobRequest.setTitle(null);
        assertNull(createJobRequest.getTitle());
    }

    @Test
    void testSetTitleWithEmptyString() {
        createJobRequest.setTitle("");
        assertEquals("", createJobRequest.getTitle());
    }

    @Test
    void testSetDescriptionAndGetDescription() {
        String description = "Develop and maintain software applications";
        createJobRequest.setDescription(description);
        assertEquals(description, createJobRequest.getDescription());
    }

    @Test
    void testSetDescriptionWithNull() {
        createJobRequest.setDescription(null);
        assertNull(createJobRequest.getDescription());
    }

    @Test
    void testSetDescriptionWithEmptyString() {
        createJobRequest.setDescription("");
        assertEquals("", createJobRequest.getDescription());
    }

    @Test
    void testSetMultipleFields() {
        String title = "Java Developer";
        String description = "Backend development with Spring Boot";
        
        createJobRequest.setTitle(title);
        createJobRequest.setDescription(description);
        
        assertEquals(title, createJobRequest.getTitle());
        assertEquals(description, createJobRequest.getDescription());
    }
}