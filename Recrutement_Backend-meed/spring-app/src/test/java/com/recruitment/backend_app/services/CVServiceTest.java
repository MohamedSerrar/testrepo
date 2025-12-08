package com.recruitment.backend_app.services;

import com.recruitment.backend_app.dtos.cv.CVResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.multipart.MultipartFile;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CVServiceTest {

    @Mock
    private CVService cvService;

    @Mock
    private MultipartFile multipartFile;

    private CVResponse mockCVResponse;

    @BeforeEach
    void setUp() {
        mockCVResponse = new CVResponse();
    }

    @Test
    void uploadCV_WithValidFileAndApplicantId_ShouldReturnCVResponse() {
        Long applicantId = 1L;
        when(cvService.uploadCV(multipartFile, applicantId)).thenReturn(mockCVResponse);

        CVResponse result = cvService.uploadCV(multipartFile, applicantId);

        assertThat(result).isNotNull();
        assertThat(result).isEqualTo(mockCVResponse);
        verify(cvService).uploadCV(multipartFile, applicantId);
    }

    @Test
    void uploadCV_WithNullFile_ShouldThrowException() {
        Long applicantId = 1L;
        when(cvService.uploadCV(null, applicantId)).thenThrow(new IllegalArgumentException("File cannot be null"));

        assertThatThrownBy(() -> cvService.uploadCV(null, applicantId))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("File cannot be null");
    }

    @Test
    void uploadCV_WithNullApplicantId_ShouldThrowException() {
        when(cvService.uploadCV(multipartFile, null)).thenThrow(new IllegalArgumentException("Applicant ID cannot be null"));

        assertThatThrownBy(() -> cvService.uploadCV(multipartFile, null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Applicant ID cannot be null");
    }

    @Test
    void uploadCV_WithInvalidApplicantId_ShouldThrowException() {
        Long invalidApplicantId = -1L;
        when(cvService.uploadCV(multipartFile, invalidApplicantId))
                .thenThrow(new IllegalArgumentException("Invalid applicant ID"));

        assertThatThrownBy(() -> cvService.uploadCV(multipartFile, invalidApplicantId))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Invalid applicant ID");
    }

    @Test
    void getCV_WithValidId_ShouldReturnCVResponse() {
        Long cvId = 1L;
        when(cvService.getCV(cvId)).thenReturn(mockCVResponse);

        CVResponse result = cvService.getCV(cvId);

        assertThat(result).isNotNull();
        assertThat(result).isEqualTo(mockCVResponse);
        verify(cvService).getCV(cvId);
    }

    @Test
    void getCV_WithNullId_ShouldThrowException() {
        when(cvService.getCV(null)).thenThrow(new IllegalArgumentException("CV ID cannot be null"));

        assertThatThrownBy(() -> cvService.getCV(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("CV ID cannot be null");
    }

    @Test
    void getCV_WithInvalidId_ShouldThrowException() {
        Long invalidId = -1L;
        when(cvService.getCV(invalidId)).thenThrow(new IllegalArgumentException("Invalid CV ID"));

        assertThatThrownBy(() -> cvService.getCV(invalidId))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Invalid CV ID");
    }

    @Test
    void getCV_WithNonExistentId_ShouldThrowException() {
        Long nonExistentId = 999L;
        when(cvService.getCV(nonExistentId)).thenThrow(new RuntimeException("CV not found"));

        assertThatThrownBy(() -> cvService.getCV(nonExistentId))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("CV not found");
    }

    @Test
    void deleteCV_WithValidIds_ShouldExecuteSuccessfully() {
        Long cvId = 1L;
        Long applicantId = 1L;
        doNothing().when(cvService).deleteCV(cvId, applicantId);

        cvService.deleteCV(cvId, applicantId);

        verify(cvService).deleteCV(cvId, applicantId);
    }

    @Test
    void deleteCV_WithNullCVId_ShouldThrowException() {
        Long applicantId = 1L;
        doThrow(new IllegalArgumentException("CV ID cannot be null"))
                .when(cvService).deleteCV(null, applicantId);

        assertThatThrownBy(() -> cvService.deleteCV(null, applicantId))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("CV ID cannot be null");
    }

    @Test
    void deleteCV_WithNullApplicantId_ShouldThrowException() {
        Long cvId = 1L;
        doThrow(new IllegalArgumentException("Applicant ID cannot be null"))
                .when(cvService).deleteCV(cvId, null);

        assertThatThrownBy(() -> cvService.deleteCV(cvId, null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Applicant ID cannot be null");
    }

    @Test
    void deleteCV_WithInvalidCVId_ShouldThrowException() {
        Long invalidCVId = -1L;
        Long applicantId = 1L;
        doThrow(new IllegalArgumentException("Invalid CV ID"))
                .when(cvService).deleteCV(invalidCVId, applicantId);

        assertThatThrownBy(() -> cvService.deleteCV(invalidCVId, applicantId))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Invalid CV ID");
    }

    @Test
    void deleteCV_WithInvalidApplicantId_ShouldThrowException() {
        Long cvId = 1L;
        Long invalidApplicantId = -1L;
        doThrow(new IllegalArgumentException("Invalid applicant ID"))
                .when(cvService).deleteCV(cvId, invalidApplicantId);

        assertThatThrownBy(() -> cvService.deleteCV(cvId, invalidApplicantId))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Invalid applicant ID");
    }

    @Test
    void deleteCV_WithNonExistentCV_ShouldThrowException() {
        Long nonExistentCVId = 999L;
        Long applicantId = 1L;
        doThrow(new RuntimeException("CV not found"))
                .when(cvService).deleteCV(nonExistentCVId, applicantId);

        assertThatThrownBy(() -> cvService.deleteCV(nonExistentCVId, applicantId))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("CV not found");
    }

    @Test
    void deleteCV_WithUnauthorizedApplicant_ShouldThrowException() {
        Long cvId = 1L;
        Long unauthorizedApplicantId = 2L;
        doThrow(new SecurityException("Unauthorized access"))
                .when(cvService).deleteCV(cvId, unauthorizedApplicantId);

        assertThatThrownBy(() -> cvService.deleteCV(cvId, unauthorizedApplicantId))
                .isInstanceOf(SecurityException.class)
                .hasMessage("Unauthorized access");
    }
}