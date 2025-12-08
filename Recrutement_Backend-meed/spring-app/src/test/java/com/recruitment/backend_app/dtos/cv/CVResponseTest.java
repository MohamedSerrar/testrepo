package com.recruitment.backend_app.dtos.cv;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

class CVResponseTest {

    @Test
    void testIdGetterAndSetter() {
        CVResponse cvResponse = new CVResponse();
        Long expectedId = 123L;
        
        cvResponse.setId(expectedId);
        
        assertThat(cvResponse.getId()).isEqualTo(expectedId);
    }

    @Test
    void testFileUrlGetterAndSetter() {
        CVResponse cvResponse = new CVResponse();
        String expectedFileUrl = "https://example.com/cv.pdf";
        
        cvResponse.setFileUrl(expectedFileUrl);
        
        assertThat(cvResponse.getFileUrl()).isEqualTo(expectedFileUrl);
    }

    @Test
    void testIdWithNullValue() {
        CVResponse cvResponse = new CVResponse();
        
        cvResponse.setId(null);
        
        assertThat(cvResponse.getId()).isNull();
    }

    @Test
    void testFileUrlWithNullValue() {
        CVResponse cvResponse = new CVResponse();
        
        cvResponse.setFileUrl(null);
        
        assertThat(cvResponse.getFileUrl()).isNull();
    }

    @Test
    void testDefaultValues() {
        CVResponse cvResponse = new CVResponse();
        
        assertThat(cvResponse.getId()).isNull();
        assertThat(cvResponse.getFileUrl()).isNull();
    }

    @Test
    void testAllFieldsSetTogether() {
        CVResponse cvResponse = new CVResponse();
        Long expectedId = 456L;
        String expectedFileUrl = "https://example.com/resume.pdf";
        
        cvResponse.setId(expectedId);
        cvResponse.setFileUrl(expectedFileUrl);
        
        assertThat(cvResponse.getId()).isEqualTo(expectedId);
        assertThat(cvResponse.getFileUrl()).isEqualTo(expectedFileUrl);
    }
}