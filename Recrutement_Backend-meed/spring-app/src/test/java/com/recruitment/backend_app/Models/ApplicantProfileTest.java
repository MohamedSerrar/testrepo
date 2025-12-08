package com.recruitment.backend_app.Models;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

class ApplicantProfileTest {

    private ApplicantProfile applicantProfile;
    
    @Mock
    private User mockUser;
    
    @Mock
    private CV mockCv;
    
    @Mock
    private Application mockApplication;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        applicantProfile = new ApplicantProfile();
    }

    @Test
    @DisplayName("Should initialize with empty collections")
    void shouldInitializeWithEmptyCollections() {
        assertThat(applicantProfile.getCvs()).isNotNull().isEmpty();
        assertThat(applicantProfile.getApplications()).isNotNull().isEmpty();
    }

    @Test
    @DisplayName("Should set and get basic properties")
    void shouldSetAndGetBasicProperties() {
        // Given
        Long id = 1L;
        String fullName = "John Doe";
        String phone = "+1234567890";
        LocalDate birthDate = LocalDate.of(1990, 1, 1);
        String address = "123 Main St";
        String linkedinUrl = "https://www.linkedin.com/in/johndoe";
        String bio = "Software developer";
        LocalDateTime now = LocalDateTime.now();

        // When
        applicantProfile.setId(id);
        applicantProfile.setUser(mockUser);
        applicantProfile.setFullName(fullName);
        applicantProfile.setPhone(phone);
        applicantProfile.setBirthDate(birthDate);
        applicantProfile.setAddress(address);
        applicantProfile.setLinkedinUrl(linkedinUrl);
        applicantProfile.setBio(bio);
        applicantProfile.setCreatedAt(now);
        applicantProfile.setUpdatedAt(now);

        // Then
        assertThat(applicantProfile.getId()).isEqualTo(id);
        assertThat(applicantProfile.getUser()).isEqualTo(mockUser);
        assertThat(applicantProfile.getFullName()).isEqualTo(fullName);
        assertThat(applicantProfile.getPhone()).isEqualTo(phone);
        assertThat(applicantProfile.getBirthDate()).isEqualTo(birthDate);
        assertThat(applicantProfile.getAddress()).isEqualTo(address);
        assertThat(applicantProfile.getLinkedinUrl()).isEqualTo(linkedinUrl);
        assertThat(applicantProfile.getBio()).isEqualTo(bio);
        assertThat(applicantProfile.getCreatedAt()).isEqualTo(now);
        assertThat(applicantProfile.getUpdatedAt()).isEqualTo(now);
    }

    @Test
    @DisplayName("Should add CV and set bidirectional relationship")
    void shouldAddCvAndSetBidirectionalRelationship() {
        // When
        applicantProfile.addCv(mockCv);

        // Then
        assertThat(applicantProfile.getCvs()).hasSize(1).contains(mockCv);
        verify(mockCv).setApplicantProfile(applicantProfile);
    }

    @Test
    @DisplayName("Should handle adding null CV")
    void shouldHandleAddingNullCv() {
        // When
        applicantProfile.addCv(null);

        // Then
        assertThat(applicantProfile.getCvs()).hasSize(1).contains((CV) null);
    }

    @Test
    @DisplayName("Should remove CV and clear bidirectional relationship")
    void shouldRemoveCvAndClearBidirectionalRelationship() {
        // Given
        applicantProfile.addCv(mockCv);
        reset(mockCv);

        // When
        applicantProfile.removeCv(mockCv);

        // Then
        assertThat(applicantProfile.getCvs()).isEmpty();
        verify(mockCv).setApplicantProfile(null);
    }

    @Test
    @DisplayName("Should handle removing non-existing CV")
    void shouldHandleRemovingNonExistingCv() {
        // Given
        CV anotherCv = mock(CV.class);
        applicantProfile.addCv(mockCv);

        // When
        applicantProfile.removeCv(anotherCv);

        // Then
        assertThat(applicantProfile.getCvs()).hasSize(1).contains(mockCv);
        verify(anotherCv).setApplicantProfile(null);
    }

    @Test
    @DisplayName("Should add application and set bidirectional relationship")
    void shouldAddApplicationAndSetBidirectionalRelationship() {
        // When
        applicantProfile.addApplication(mockApplication);

        // Then
        assertThat(applicantProfile.getApplications()).hasSize(1).contains(mockApplication);
        verify(mockApplication).setApplicantProfile(applicantProfile);
    }

    @Test
    @DisplayName("Should handle adding null application")
    void shouldHandleAddingNullApplication() {
        // When
        applicantProfile.addApplication(null);

        // Then
        assertThat(applicantProfile.getApplications()).hasSize(1).contains((Application) null);
    }

    @Test
    @DisplayName("Should remove application and clear bidirectional relationship")
    void shouldRemoveApplicationAndClearBidirectionalRelationship() {
        // Given
        applicantProfile.addApplication(mockApplication);
        reset(mockApplication);

        // When
        applicantProfile.removeApplication(mockApplication);

        // Then
        assertThat(applicantProfile.getApplications()).isEmpty();
        verify(mockApplication).setApplicantProfile(null);
    }

    @Test
    @DisplayName("Should handle removing non-existing application")
    void shouldHandleRemovingNonExistingApplication() {
        // Given
        Application anotherApplication = mock(Application.class);
        applicantProfile.addApplication(mockApplication);

        // When
        applicantProfile.removeApplication(anotherApplication);

        // Then
        assertThat(applicantProfile.getApplications()).hasSize(1).contains(mockApplication);
        verify(anotherApplication).setApplicantProfile(null);
    }

    @Test
    @DisplayName("Should handle multiple CV operations")
    void shouldHandleMultipleCvOperations() {
        // Given
        CV cv1 = mock(CV.class);
        CV cv2 = mock(CV.class);

        // When
        applicantProfile.addCv(cv1);
        applicantProfile.addCv(cv2);
        applicantProfile.removeCv(cv1);

        // Then
        assertThat(applicantProfile.getCvs()).hasSize(1).contains(cv2);
        verify(cv1).setApplicantProfile(applicantProfile);
        verify(cv1).setApplicantProfile(null);
        verify(cv2).setApplicantProfile(applicantProfile);
    }

    @Test
    @DisplayName("Should handle multiple application operations")
    void shouldHandleMultipleApplicationOperations() {
        // Given
        Application app1 = mock(Application.class);
        Application app2 = mock(Application.class);

        // When
        applicantProfile.addApplication(app1);
        applicantProfile.addApplication(app2);
        applicantProfile.removeApplication(app1);

        // Then
        assertThat(applicantProfile.getApplications()).hasSize(1).contains(app2);
        verify(app1).setApplicantProfile(applicantProfile);
        verify(app1).setApplicantProfile(null);
        verify(app2).setApplicantProfile(applicantProfile);
    }

    @Test
    @DisplayName("Should maintain equals and hashCode contract")
    void shouldMaintainEqualsAndHashCodeContract() {
        // Given
        ApplicantProfile profile1 = new ApplicantProfile();
        profile1.setId(1L);
        profile1.setUser(mockUser);

        ApplicantProfile profile2 = new ApplicantProfile();
        profile2.setId(1L);
        profile2.setUser(mockUser);

        ApplicantProfile profile3 = new ApplicantProfile();
        profile3.setId(2L);
        profile3.setUser(mockUser);

        // Then
        assertThat(profile1).isEqualTo(profile2);
        assertThat(profile1).isNotEqualTo(profile3);
        assertThat(profile1.hashCode()).isEqualTo(profile2.hashCode());
    }
}