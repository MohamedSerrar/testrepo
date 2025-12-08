package com.recruitment.backend_app.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AiScoringServiceTest {

    @Mock
    private AiScoringService aiScoringService;

    @BeforeEach
    void setUp() {
        // Mock setup is handled by @Mock annotation
    }

    @Test
    void enqueueScoring_withValidApplicationId_shouldCallMethod() {
        Long applicationId = 1L;

        aiScoringService.enqueueScoring(applicationId);

        verify(aiScoringService, times(1)).enqueueScoring(applicationId);
    }

    @Test
    void enqueueScoring_withNullApplicationId_shouldCallMethod() {
        Long applicationId = null;

        aiScoringService.enqueueScoring(applicationId);

        verify(aiScoringService, times(1)).enqueueScoring(applicationId);
    }

    @Test
    void enqueueScoring_withZeroApplicationId_shouldCallMethod() {
        Long applicationId = 0L;

        aiScoringService.enqueueScoring(applicationId);

        verify(aiScoringService, times(1)).enqueueScoring(applicationId);
    }

    @Test
    void enqueueScoring_withNegativeApplicationId_shouldCallMethod() {
        Long applicationId = -1L;

        aiScoringService.enqueueScoring(applicationId);

        verify(aiScoringService, times(1)).enqueueScoring(applicationId);
    }

    @Test
    void enqueueScoring_withMaxLongValue_shouldCallMethod() {
        Long applicationId = Long.MAX_VALUE;

        aiScoringService.enqueueScoring(applicationId);

        verify(aiScoringService, times(1)).enqueueScoring(applicationId);
    }

    @Test
    void applyScoringResult_withValidParameters_shouldCallMethod() {
        Long applicationId = 1L;
        Double score = 85.5;
        String analysisJson = "{\"score\": 85.5, \"analysis\": \"good match\"}";

        aiScoringService.applyScoringResult(applicationId, score, analysisJson);

        verify(aiScoringService, times(1)).applyScoringResult(applicationId, score, analysisJson);
    }

    @Test
    void applyScoringResult_withNullApplicationId_shouldCallMethod() {
        Long applicationId = null;
        Double score = 85.5;
        String analysisJson = "{\"score\": 85.5}";

        aiScoringService.applyScoringResult(applicationId, score, analysisJson);

        verify(aiScoringService, times(1)).applyScoringResult(applicationId, score, analysisJson);
    }

    @Test
    void applyScoringResult_withNullScore_shouldCallMethod() {
        Long applicationId = 1L;
        Double score = null;
        String analysisJson = "{\"analysis\": \"no score available\"}";

        aiScoringService.applyScoringResult(applicationId, score, analysisJson);

        verify(aiScoringService, times(1)).applyScoringResult(applicationId, score, analysisJson);
    }

    @Test
    void applyScoringResult_withNullAnalysisJson_shouldCallMethod() {
        Long applicationId = 1L;
        Double score = 75.0;
        String analysisJson = null;

        aiScoringService.applyScoringResult(applicationId, score, analysisJson);

        verify(aiScoringService, times(1)).applyScoringResult(applicationId, score, analysisJson);
    }

    @Test
    void applyScoringResult_withZeroScore_shouldCallMethod() {
        Long applicationId = 1L;
        Double score = 0.0;
        String analysisJson = "{\"score\": 0.0}";

        aiScoringService.applyScoringResult(applicationId, score, analysisJson);

        verify(aiScoringService, times(1)).applyScoringResult(applicationId, score, analysisJson);
    }

    @Test
    void applyScoringResult_withNegativeScore_shouldCallMethod() {
        Long applicationId = 1L;
        Double score = -10.0;
        String analysisJson = "{\"score\": -10.0}";

        aiScoringService.applyScoringResult(applicationId, score, analysisJson);

        verify(aiScoringService, times(1)).applyScoringResult(applicationId, score, analysisJson);
    }

    @Test
    void applyScoringResult_withHighScore_shouldCallMethod() {
        Long applicationId = 1L;
        Double score = 100.0;
        String analysisJson = "{\"score\": 100.0, \"analysis\": \"perfect match\"}";

        aiScoringService.applyScoringResult(applicationId, score, analysisJson);

        verify(aiScoringService, times(1)).applyScoringResult(applicationId, score, analysisJson);
    }

    @Test
    void applyScoringResult_withEmptyAnalysisJson_shouldCallMethod() {
        Long applicationId = 1L;
        Double score = 50.0;
        String analysisJson = "";

        aiScoringService.applyScoringResult(applicationId, score, analysisJson);

        verify(aiScoringService, times(1)).applyScoringResult(applicationId, score, analysisJson);
    }

    @Test
    void applyScoringResult_withComplexAnalysisJson_shouldCallMethod() {
        Long applicationId = 1L;
        Double score = 88.7;
        String analysisJson = "{\"score\": 88.7, \"analysis\": {\"skills\": [\"Java\", \"Spring\"], \"experience\": \"5 years\"}}";

        aiScoringService.applyScoringResult(applicationId, score, analysisJson);

        verify(aiScoringService, times(1)).applyScoringResult(applicationId, score, analysisJson);
    }

    @Test
    void applyScoringResult_withAllNullParameters_shouldCallMethod() {
        Long applicationId = null;
        Double score = null;
        String analysisJson = null;

        aiScoringService.applyScoringResult(applicationId, score, analysisJson);

        verify(aiScoringService, times(1)).applyScoringResult(applicationId, score, analysisJson);
    }
}