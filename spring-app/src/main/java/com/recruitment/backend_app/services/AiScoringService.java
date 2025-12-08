package com.recruitment.backend_app.services;

public interface AiScoringService {
    /**
     * Enqueue CV/job for scoring. Implementations should be async and resilient.
     */
    void enqueueScoring(Long applicationId);

    /**
     * Called by the async worker / webhook to apply results.
     */
    void applyScoringResult(Long applicationId, Double score, String analysisJson);
}
