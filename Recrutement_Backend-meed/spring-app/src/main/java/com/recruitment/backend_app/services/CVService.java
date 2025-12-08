package com.recruitment.backend_app.services;

import com.recruitment.backend_app.dtos.cv.CVResponse;
import org.springframework.web.multipart.MultipartFile;

public interface CVService {
    CVResponse uploadCV(MultipartFile file, Long applicantId);
    CVResponse getCV(Long id);
    void deleteCV(Long id, Long applicantId);
}
