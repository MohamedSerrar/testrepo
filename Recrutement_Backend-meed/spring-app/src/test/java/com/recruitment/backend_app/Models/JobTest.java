package com.recruitment.backend_app.Models;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDateTime;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class JobTest {

    private Job job;
    
    @Mock
    private RecruiterProfile mockRecruiterProfile;
    
    @Mock
    private Application mockApplication;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        job = new Job();
    }

    @Test
    @DisplayName("Should create job with default values")
    void shouldCreateJobWithDefaultValues() {
        assertEquals(Job.JobStatus.OPEN, job.getStatus());
        assertNotNull(job.getApplications());
        assertTrue(job.getApplications().isEmpty());
    }

    @Test
    @DisplayName("Should set and get all properties correctly")
    void shouldSetAndGetAllPropertiesCorrectly() {
        // Given
        Long id = 1L;
        String title = "Software Developer";
        String description = "Java developer position";
        String location = "Paris";
        String contractType = "CDI";
        Integer salaryMin = 50000;
        Integer salaryMax = 70000;
        Integer experienceYears = 3;
        String requirements = "{\"skills\": [\"Java\", \"Spring\"]}";
        LocalDateTime deadline = LocalDateTime.now().plusDays(30);
        LocalDateTime createdAt = LocalDateTime.now();
        LocalDateTime updatedAt = LocalDateTime.now();

        // When
        job.setId(id);
        job.setRecruiterProfile(mockRecruiterProfile);
        job.setTitle(title);
        job.setDescription(description);
        job.setLocation(location);
        job.setContractType(contractType);
        job.setSalaryMin(salaryMin);
        job.setSalaryMax(salaryMax);
        job.setExperienceYears(experienceYears);
        job.setRequirements(requirements);
        job.setStatus(Job.JobStatus.CLOSED);
        job.setDeadline(deadline);
        job.setCreatedAt(createdAt);
        job.setUpdatedAt(updatedAt);

        // Then
        assertEquals(id, job.getId());
        assertEquals(mockRecruiterProfile, job.getRecruiterProfile());
        assertEquals(title, job.getTitle());
        assertEquals(description, job.getDescription());
        assertEquals(location, job.getLocation());
        assertEquals(contractType, job.getContractType());
        assertEquals(salaryMin, job.getSalaryMin());
        assertEquals(salaryMax, job.getSalaryMax());
        assertEquals(experienceYears, job.getExperienceYears());
        assertEquals(requirements, job.getRequirements());
        assertEquals(Job.JobStatus.CLOSED, job.getStatus());
        assertEquals(deadline, job.getDeadline());
        assertEquals(createdAt, job.getCreatedAt());
        assertEquals(updatedAt, job.getUpdatedAt());
    }

    @Test
    @DisplayName("Should add application and maintain bidirectional relationship")
    void shouldAddApplicationAndMaintainBidirectionalRelationship() {
        // Given
        assertTrue(job.getApplications().isEmpty());

        // When
        job.addApplication(mockApplication);

        // Then
        assertTrue(job.getApplications().contains(mockApplication));
        assertEquals(1, job.getApplications().size());
        verify(mockApplication).setJob(job);
    }

    @Test
    @DisplayName("Should remove application and maintain bidirectional relationship")
    void shouldRemoveApplicationAndMaintainBidirectionalRelationship() {
        // Given
        job.addApplication(mockApplication);
        assertTrue(job.getApplications().contains(mockApplication));

        // When
        job.removeApplication(mockApplication);

        // Then
        assertFalse(job.getApplications().contains(mockApplication));
        assertTrue(job.getApplications().isEmpty());
        verify(mockApplication).setJob(null);
    }

//     @Test
//     @DisplayName("Should validate salary when both salaryMin and salaryMax are null")
//     void shouldValidateSalaryWhenBothSalariesAreNull() {
        // Given
//         job.setSalaryMin(null);
//         job.setSalaryMax(null);
// 
        // When & Then
//         assertDoesNotThrow(() -> {
            // Simulate @PrePersist/@PreUpdate call
//             job.validateSalary();
//         });
//     }

//     @Test
//     @DisplayName("Should validate salary when salaryMin is null")
//     void shouldValidateSalaryWhenSalaryMinIsNull() {
        // Given
//         job.setSalaryMin(null);
//         job.setSalaryMax(70000);
// 
        // When & Then
//         assertDoesNotThrow(() -> {
//             job.validateSalary();
//         });
//     }

//     @Test
//     @DisplayName("Should validate salary when salaryMax is null")
//     void shouldValidateSalaryWhenSalaryMaxIsNull() {
        // Given
//         job.setSalaryMin(50000);
//         job.setSalaryMax(null);
// 
        // When & Then
//         assertDoesNotThrow(() -> {
//             job.validateSalary();
//         });
//     }

//     @Test
//     @DisplayName("Should validate salary when salaryMin is less than salaryMax")
//     void shouldValidateSalaryWhenSalaryMinIsLessThanSalaryMax() {
        // Given
//         job.setSalaryMin(50000);
//         job.setSalaryMax(70000);
// 
        // When & Then
//         assertDoesNotThrow(() -> {
//             job.validateSalary();
//         });
//     }

//     @Test
//     @DisplayName("Should validate salary when salaryMin equals salaryMax")
//     void shouldValidateSalaryWhenSalaryMinEqualsSalaryMax() {
        // Given
//         job.setSalaryMin(60000);
//         job.setSalaryMax(60000);
// 
        // When & Then
//         assertDoesNotThrow(() -> {
//             job.validateSalary();
//         });
//     }

//     @Test
//     @DisplayName("Should throw exception when salaryMin is greater than salaryMax")
//     void shouldThrowExceptionWhenSalaryMinIsGreaterThanSalaryMax() {
        // Given
//         job.setSalaryMin(80000);
//         job.setSalaryMax(60000);
// 
        // When & Then
//         IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
//             job.validateSalary();
//         });
//         assertEquals("salaryMin cannot be greater than salaryMax", exception.getMessage());
//     }

    @Test
    @DisplayName("Should test JobStatus enum values")
    void shouldTestJobStatusEnumValues() {
        assertEquals(3, Job.JobStatus.values().length);
        assertEquals(Job.JobStatus.OPEN, Job.JobStatus.valueOf("OPEN"));
        assertEquals(Job.JobStatus.CLOSED, Job.JobStatus.valueOf("CLOSED"));
        assertEquals(Job.JobStatus.FILLED, Job.JobStatus.valueOf("FILLED"));
    }

    @Test
    @DisplayName("Should test equals and hashCode with id")
    void shouldTestEqualsAndHashCodeWithId() {
        // Given
        Job job1 = new Job();
        job1.setId(1L);
        job1.setRecruiterProfile(mockRecruiterProfile);

        Job job2 = new Job();
        job2.setId(1L);
        job2.setRecruiterProfile(mockRecruiterProfile);

        Job job3 = new Job();
        job3.setId(2L);
        job3.setRecruiterProfile(mockRecruiterProfile);

        // Then
        assertEquals(job1, job2);
        assertEquals(job1.hashCode(), job2.hashCode());
        assertNotEquals(job1, job3);
        assertNotEquals(job1.hashCode(), job3.hashCode());
    }

    @Test
    @DisplayName("Should test toString method")
    void shouldTestToStringMethod() {
        // Given
        job.setId(1L);
        job.setTitle("Test Job");

        // When
        String toString = job.toString();

        // Then
        assertNotNull(toString);
        assertTrue(toString.contains("Job"));
        assertTrue(toString.contains("id=1"));
        assertTrue(toString.contains("title=Test Job"));
    }

    @Test
    @DisplayName("Should initialize applications list as empty ArrayList")
    void shouldInitializeApplicationsListAsEmptyArrayList() {
        // Given & When
        Job newJob = new Job();

        // Then
        assertNotNull(newJob.getApplications());
        assertTrue(newJob.getApplications() instanceof ArrayList);
        assertTrue(newJob.getApplications().isEmpty());
    }
}