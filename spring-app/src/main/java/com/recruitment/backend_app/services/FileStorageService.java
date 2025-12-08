package com.recruitment.backend_app.services;

import org.springframework.web.multipart.MultipartFile;

public interface FileStorageService {
    String store(MultipartFile file, String path);
    byte[] loadAsBytes(String url);
    void delete(String url);
}
