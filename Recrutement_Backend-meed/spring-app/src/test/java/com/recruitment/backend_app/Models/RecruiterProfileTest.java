package com.recruitment.backend_app.Models;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

class RecruiterProfileTest {

    private RecruiterProfile recruiterProfile;
    
    @Mock
    private User mockUser;
    
    @Mock
    private Job mockJob;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        recruiterProfile = new RecruiterProfile();
    }

    @Test
    @DisplayName("Should create RecruiterProfile with default constructor")
    void shouldCreateRecruiterProfileWithDefaultConstructor() {
        RecruiterProfile profile = new RecruiterProfile();
        
        assertThat(profile).isNotNull();
        assertThat(profile.getJobs()).isNotNull();
        assertThat(profile.getJobs()).isEmpty();
    }

    @Test
    @DisplayName("Should set and get all basic properties")
    void shouldSetAndGetAllBasicProperties() {
        LocalDateTime now = LocalDateTime.now();
        
        recruiterProfile.setId(1L);
        recruiterProfile.setUser(mockUser);
        recruiterProfile.setCompanyName("Tech Corp");
        recruiterProfile.setPosition("HR Manager");
        recruiterProfile.setPhone("+1234567890");
        recruiterProfile.setBio("Experienced recruiter");
        recruiterProfile.setCreatedAt(now);
        recruiterProfile.setUpdatedAt(now);
        
        assertThat(recruiterProfile.getId()).isEqualTo(1L);
        assertThat(recruiterProfile.getUser()).isEqualTo(mockUser);
        assertThat(recruiterProfile.getCompanyName()).isEqualTo("Tech Corp");
        assertThat(recruiterProfile.getPosition()).isEqualTo("HR Manager");
        assertThat(recruiterProfile.getPhone()).isEqualTo("+1234567890");
        assertThat(recruiterProfile.getBio()).isEqualTo("Experienced recruiter");
        assertThat(recruiterProfile.getCreatedAt()).isEqualTo(now);
        assertThat(recruiterProfile.getUpdatedAt()).isEqualTo(now);
    }

    @Test
    @DisplayName("Should add job successfully and set bidirectional relationship")
    void shouldAddJobSuccessfully() {
        recruiterProfile.addJob(mockJob);
        
        assertThat(recruiterProfile.getJobs()).hasSize(1);
        assertThat(recruiterProfile.getJobs()).contains(mockJob);
        verify(mockJob).setRecruiterProfile(recruiterProfile);
    }

    @Test
    @DisplayName("Should add multiple jobs successfully")
    void shouldAddMultipleJobsSuccessfully() {
        Job mockJob2 = mock(Job.class);
        
        recruiterProfile.addJob(mockJob);
        recruiterProfile.addJob(mockJob2);
        
        assertThat(recruiterProfile.getJobs()).hasSize(2);
        assertThat(recruiterProfile.getJobs()).containsExactly(mockJob, mockJob2);
        verify(mockJob).setRecruiterProfile(recruiterProfile);
        verify(mockJob2).setRecruiterProfile(recruiterProfile);
    }

    @Test
    @DisplayName("Should handle null job in addJob method")
    void shouldHandleNullJobInAddJob() {
        recruiterProfile.addJob(null);
        
        assertThat(recruiterProfile.getJobs()).hasSize(1);
        assertThat(recruiterProfile.getJobs()).contains(null);
    }

    @Test
    @DisplayName("Should remove job successfully and clear bidirectional relationship")
    void shouldRemoveJobSuccessfully() {
        recruiterProfile.addJob(mockJob);
        
        recruiterProfile.removeJob(mockJob);
        
        assertThat(recruiterProfile.getJobs()).isEmpty();
        verify(mockJob).setRecruiterProfile(null);
    }

    @Test
    @DisplayName("Should handle removing non-existent job")
    void shouldHandleRemovingNonExistentJob() {
        Job anotherJob = mock(Job.class);
        recruiterProfile.addJob(mockJob);
        
        recruiterProfile.removeJob(anotherJob);
        
        assertThat(recruiterProfile.getJobs()).hasSize(1);
        assertThat(recruiterProfile.getJobs()).contains(mockJob);
        verify(anotherJob).setRecruiterProfile(null);
    }

    @Test
    @DisplayName("Should handle null job in removeJob method")
    void shouldHandleNullJobInRemoveJob() {
        recruiterProfile.addJob(mockJob);
        
        recruiterProfile.removeJob(null);
        
        assertThat(recruiterProfile.getJobs()).hasSize(1);
        assertThat(recruiterProfile.getJobs()).contains(mockJob);
    }

    @Test
    @DisplayName("Should initialize jobs list as empty ArrayList")
    void shouldInitializeJobsListAsEmptyArrayList() {
        assertThat(recruiterProfile.getJobs()).isInstanceOf(ArrayList.class);
        assertThat(recruiterProfile.getJobs()).isEmpty();
    }

    @Test
    @DisplayName("Should set jobs list directly")
    void shouldSetJobsListDirectly() {
        List<Job> jobsList = new ArrayList<>();
        jobsList.add(mockJob);
        
        recruiterProfile.setJobs(jobsList);
        
        assertThat(recruiterProfile.getJobs()).isEqualTo(jobsList);
        assertThat(recruiterProfile.getJobs()).hasSize(1);
        assertThat(recruiterProfile.getJobs()).contains(mockJob);
    }

    @Test
    @DisplayName("Should test equals and hashCode with id and user")
    void shouldTestEqualsAndHashCodeWithIdAndUser() {
        RecruiterProfile profile1 = new RecruiterProfile();
        RecruiterProfile profile2 = new RecruiterProfile();
        
        profile1.setId(1L);
        profile1.setUser(mockUser);
        
        profile2.setId(1L);
        profile2.setUser(mockUser);
        
        assertThat(profile1).isEqualTo(profile2);
        assertThat(profile1.hashCode()).isEqualTo(profile2.hashCode());
    }

    @Test
    @DisplayName("Should test equals returns false for different objects")
    void shouldTestEqualsReturnsFalseForDifferentObjects() {
        User anotherUser = mock(User.class);
        
        RecruiterProfile profile1 = new RecruiterProfile();
        RecruiterProfile profile2 = new RecruiterProfile();
        
        profile1.setId(1L);
        profile1.setUser(mockUser);
        
        profile2.setId(2L);
        profile2.setUser(anotherUser);
        
        assertThat(profile1).isNotEqualTo(profile2);
    }

    @Test
    @DisplayName("Should test toString method")
    void shouldTestToStringMethod() {
        recruiterProfile.setId(1L);
        recruiterProfile.setCompanyName("Tech Corp");
        
        String toString = recruiterProfile.toString();
        
        assertThat(toString).contains("RecruiterProfile");
        assertThat(toString).contains("id=1");
        assertThat(toString).contains("companyName=Tech Corp");
    }
}