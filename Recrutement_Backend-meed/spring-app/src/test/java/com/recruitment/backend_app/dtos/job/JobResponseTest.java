package com.recruitment.backend_app.dtos.job;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class JobResponseTest {

    private JobResponse jobResponse;

    @BeforeEach
    void setUp() {
        jobResponse = new JobResponse();
    }

    @Test
    void testGetAndSetIdWithValidValue() {
        Long expectedId = 123L;
        jobResponse.setId(expectedId);
        assertEquals(expectedId, jobResponse.getId());
    }

    @Test
    void testGetAndSetIdWithNull() {
        jobResponse.setId(null);
        assertNull(jobResponse.getId());
    }

    @Test
    void testGetAndSetTitleWithValidValue() {
        String expectedTitle = "Software Engineer";
        jobResponse.setTitle(expectedTitle);
        assertEquals(expectedTitle, jobResponse.getTitle());
    }

    @Test
    void testGetAndSetTitleWithNull() {
        jobResponse.setTitle(null);
        assertNull(jobResponse.getTitle());
    }

    @Test
    void testGetAndSetTitleWithEmptyString() {
        String expectedTitle = "";
        jobResponse.setTitle(expectedTitle);
        assertEquals(expectedTitle, jobResponse.getTitle());
    }

    @Test
    void testGetAndSetDescriptionWithValidValue() {
        String expectedDescription = "Develop and maintain software applications";
        jobResponse.setDescription(expectedDescription);
        assertEquals(expectedDescription, jobResponse.getDescription());
    }

    @Test
    void testGetAndSetDescriptionWithNull() {
        jobResponse.setDescription(null);
        assertNull(jobResponse.getDescription());
    }

    @Test
    void testGetAndSetDescriptionWithEmptyString() {
        String expectedDescription = "";
        jobResponse.setDescription(expectedDescription);
        assertEquals(expectedDescription, jobResponse.getDescription());
    }

    @Test
    void testInitialStateOfJobResponse() {
        JobResponse newJobResponse = new JobResponse();
        assertNull(newJobResponse.getId());
        assertNull(newJobResponse.getTitle());
        assertNull(newJobResponse.getDescription());
    }

    @Test
    void testSetAllFieldsAndVerifyGetters() {
        Long expectedId = 456L;
        String expectedTitle = "Data Analyst";
        String expectedDescription = "Analyze data and generate insights";

        jobResponse.setId(expectedId);
        jobResponse.setTitle(expectedTitle);
        jobResponse.setDescription(expectedDescription);

        assertEquals(expectedId, jobResponse.getId());
        assertEquals(expectedTitle, jobResponse.getTitle());
        assertEquals(expectedDescription, jobResponse.getDescription());
    }
}