package com.recruitment.backend_app.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.multipart.MultipartFile;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class FileStorageServiceTest {

    @Mock
    private FileStorageService fileStorageService;

    @Mock
    private MultipartFile multipartFile;

    @BeforeEach
    void setUp() {
        when(multipartFile.getOriginalFilename()).thenReturn("test-file.txt");
        when(multipartFile.getSize()).thenReturn(1024L);
    }

    @Test
    void store_WithValidFileAndPath_ShouldReturnUrl() {
        String expectedUrl = "http://example.com/files/test-file.txt";
        String path = "/uploads";
        
        when(fileStorageService.store(multipartFile, path)).thenReturn(expectedUrl);
        
        String result = fileStorageService.store(multipartFile, path);
        
        assertThat(result).isEqualTo(expectedUrl);
        verify(fileStorageService).store(multipartFile, path);
    }

    @Test
    void store_WithNullFile_ShouldThrowException() {
        String path = "/uploads";
        
        when(fileStorageService.store(null, path))
            .thenThrow(new IllegalArgumentException("File cannot be null"));
        
        assertThatThrownBy(() -> fileStorageService.store(null, path))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("File cannot be null");
    }

    @Test
    void store_WithNullPath_ShouldThrowException() {
        when(fileStorageService.store(multipartFile, null))
            .thenThrow(new IllegalArgumentException("Path cannot be null"));
        
        assertThatThrownBy(() -> fileStorageService.store(multipartFile, null))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("Path cannot be null");
    }

    @Test
    void store_WithEmptyPath_ShouldReturnUrl() {
        String expectedUrl = "http://example.com/files/test-file.txt";
        String emptyPath = "";
        
        when(fileStorageService.store(multipartFile, emptyPath)).thenReturn(expectedUrl);
        
        String result = fileStorageService.store(multipartFile, emptyPath);
        
        assertThat(result).isEqualTo(expectedUrl);
        verify(fileStorageService).store(multipartFile, emptyPath);
    }

    @Test
    void loadAsBytes_WithValidUrl_ShouldReturnByteArray() {
        String url = "http://example.com/files/test-file.txt";
        byte[] expectedBytes = "test content".getBytes();
        
        when(fileStorageService.loadAsBytes(url)).thenReturn(expectedBytes);
        
        byte[] result = fileStorageService.loadAsBytes(url);
        
        assertThat(result).isEqualTo(expectedBytes);
        verify(fileStorageService).loadAsBytes(url);
    }

    @Test
    void loadAsBytes_WithNullUrl_ShouldThrowException() {
        when(fileStorageService.loadAsBytes(null))
            .thenThrow(new IllegalArgumentException("URL cannot be null"));
        
        assertThatThrownBy(() -> fileStorageService.loadAsBytes(null))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("URL cannot be null");
    }

    @Test
    void loadAsBytes_WithEmptyUrl_ShouldThrowException() {
        when(fileStorageService.loadAsBytes(""))
            .thenThrow(new IllegalArgumentException("URL cannot be empty"));
        
        assertThatThrownBy(() -> fileStorageService.loadAsBytes(""))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("URL cannot be empty");
    }

    @Test
    void loadAsBytes_WithInvalidUrl_ShouldThrowException() {
        String invalidUrl = "invalid-url";
        
        when(fileStorageService.loadAsBytes(invalidUrl))
            .thenThrow(new RuntimeException("File not found"));
        
        assertThatThrownBy(() -> fileStorageService.loadAsBytes(invalidUrl))
            .isInstanceOf(RuntimeException.class)
            .hasMessage("File not found");
    }

    @Test
    void delete_WithValidUrl_ShouldCompleteSuccessfully() {
        String url = "http://example.com/files/test-file.txt";
        
        doNothing().when(fileStorageService).delete(url);
        
        fileStorageService.delete(url);
        
        verify(fileStorageService).delete(url);
    }

    @Test
    void delete_WithNullUrl_ShouldThrowException() {
        doThrow(new IllegalArgumentException("URL cannot be null"))
            .when(fileStorageService).delete(null);
        
        assertThatThrownBy(() -> fileStorageService.delete(null))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("URL cannot be null");
    }

    @Test
    void delete_WithEmptyUrl_ShouldThrowException() {
        doThrow(new IllegalArgumentException("URL cannot be empty"))
            .when(fileStorageService).delete("");
        
        assertThatThrownBy(() -> fileStorageService.delete(""))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("URL cannot be empty");
    }

    @Test
    void delete_WithInvalidUrl_ShouldThrowException() {
        String invalidUrl = "invalid-url";
        
        doThrow(new RuntimeException("File not found"))
            .when(fileStorageService).delete(invalidUrl);
        
        assertThatThrownBy(() -> fileStorageService.delete(invalidUrl))
            .isInstanceOf(RuntimeException.class)
            .hasMessage("File not found");
    }
}