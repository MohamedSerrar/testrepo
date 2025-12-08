package com.recruitment.backend_app.repositories;

import com.recruitment.backend_app.Models.Application;
import com.recruitment.backend_app.Models.Application.ApplicationStatus;
import com.recruitment.backend_app.Models.ApplicantProfile;
import com.recruitment.backend_app.Models.Job;
import com.recruitment.backend_app.Models.CV;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public interface ApplicationRepository extends JpaRepository<Application, Long>, JpaSpecificationExecutor<Application> {

    // ========== Recherche simple ==========

    List<Application> findByApplicantProfile(ApplicantProfile profile);
    List<Application> findByJob(Job job);
    List<Application> findByStatus(ApplicationStatus status);

    Page<Application> findByApplicantProfile(ApplicantProfile profile, Pageable pageable);
    Page<Application> findByJob(Job job, Pageable pageable);
    Page<Application> findByStatus(ApplicationStatus status, Pageable pageable);

    // ========== Recherche par IDs ==========

    Page<Application> findByApplicantProfileId(Long applicantId, Pageable pageable);
    
    @Query("SELECT a FROM Application a WHERE a.job.id = :jobId ORDER BY a.appliedAt DESC")
    Page<Application> findByJobId(@Param("jobId") Long jobId, Pageable pageable);
    
    List<Application> findByApplicantProfileIdOrderByAppliedAtDesc(Long applicantId);
    List<Application> findByJobIdOrderByAppliedAtDesc(Long jobId);

    // ========== Vérification & Recherche unique ==========

    boolean existsByApplicantProfileIdAndJobId(Long applicantId, Long jobId);

    Optional<Application> findByApplicantProfileIdAndJobId(Long applicantId, Long jobId);

    // ========== Recherche avec tri par score IA ==========

    @Query("SELECT a FROM Application a WHERE a.job.id = :jobId AND a.aiScore IS NOT NULL ORDER BY a.aiScore DESC")
    Page<Application> findTopCandidatesByJob(@Param("jobId") Long jobId, Pageable pageable);

    @Query("SELECT a FROM Application a WHERE a.job.id = :jobId AND a.aiScore >= :minScore ORDER BY a.aiScore DESC")
    List<Application> findQualifiedCandidates(@Param("jobId") Long jobId, @Param("minScore") Double minScore);

    // Candidatures en attente de scoring IA
    @Query("SELECT a FROM Application a WHERE a.aiScore IS NULL AND a.status = 'PENDING' ORDER BY a.appliedAt ASC")
    List<Application> findPendingForAiScoring();

    @Query("SELECT a FROM Application a WHERE a.aiScore IS NULL AND a.status = 'PENDING' ORDER BY a.appliedAt ASC")
    Page<Application> findPendingForAiScoring(Pageable pageable);

    // ========== Recherche avancée multi-filtres ==========

    @Query("""
        SELECT a FROM Application a
        WHERE (:status IS NULL OR a.status = :status)
          AND (:applicantId IS NULL OR a.applicantProfile.id = :applicantId)
          AND (:jobId IS NULL OR a.job.id = :jobId)
          AND (:minScore IS NULL OR a.aiScore >= :minScore)
        ORDER BY a.appliedAt DESC
    """)
    Page<Application> advancedSearch(
        @Param("status") ApplicationStatus status,
        @Param("applicantId") Long applicantId,
        @Param("jobId") Long jobId,
        @Param("minScore") Double minScore,
        Pageable pageable
    );

    // Recherche pour un recruteur (toutes ses offres)
    @Query("""
        SELECT a FROM Application a
        WHERE a.job.recruiterProfile.id = :recruiterId
          AND (:status IS NULL OR a.status = :status)
        ORDER BY a.appliedAt DESC
    """)
    Page<Application> findByRecruiterIdAndStatus(
        @Param("recruiterId") Long recruiterId, 
        @Param("status") ApplicationStatus status,
        Pageable pageable
    );

    // ========== Statistiques ==========

    long countByApplicantProfileId(Long applicantId);
    long countByJobId(Long jobId);
    long countByStatus(ApplicationStatus status);

    @Query("SELECT COUNT(a) FROM Application a WHERE a.job.id = :jobId AND a.status = :status")
    long countByJobIdAndStatus(@Param("jobId") Long jobId, @Param("status") ApplicationStatus status);

    // Statistiques par job
    @Query("SELECT a.job.id, COUNT(a) FROM Application a GROUP BY a.job.id")
    List<Object[]> countApplicationsByJob();

    // Statistiques pour un recruteur
    @Query("""
        SELECT a.status, COUNT(a)
        FROM Application a
        WHERE a.job.recruiterProfile.id = :recruiterId
        GROUP BY a.status
    """)
    List<Object[]> getApplicationStatsByRecruiter(@Param("recruiterId") Long recruiterId);

    // Statistiques détaillées par job
    @Query("""
        SELECT NEW map(
            a.status as status,
            COUNT(a) as count,
            AVG(a.aiScore) as avgScore
        )
        FROM Application a
        WHERE a.job.id = :jobId
        GROUP BY a.status
    """)
    List<Map<String, Object>> getJobApplicationStats(@Param("jobId") Long jobId);

    // ========== Filtre par date ==========

    List<Application> findByAppliedAtAfter(LocalDateTime date);
    List<Application> findByAppliedAtBefore(LocalDateTime date);
    List<Application> findByAppliedAtBetween(LocalDateTime start, LocalDateTime end);

    @Query("SELECT a FROM Application a WHERE DATE(a.appliedAt) = DATE(:date)")
    List<Application> findByAppliedAtDate(@Param("date") LocalDateTime date);

    // Candidatures récentes (dernières 24h, 7 jours, etc.)
    @Query("SELECT a FROM Application a WHERE a.appliedAt >= :since ORDER BY a.appliedAt DESC")
    List<Application> findRecentApplications(@Param("since") LocalDateTime since);

    // ========== Optimisation JOIN FETCH ==========

    @Query("SELECT a FROM Application a " +
           "LEFT JOIN FETCH a.job " +
           "LEFT JOIN FETCH a.applicantProfile " +
           "LEFT JOIN FETCH a.cv " +
           "WHERE a.id = :id")
    Optional<Application> findByIdWithDetails(@Param("id") Long id);

    @Query("SELECT DISTINCT a FROM Application a " +
           "LEFT JOIN FETCH a.job j " +
           "LEFT JOIN FETCH j.recruiterProfile " +
           "LEFT JOIN FETCH a.applicantProfile ap " +
           "LEFT JOIN FETCH a.cv " +
           "WHERE a.id = :id")
    Optional<Application> findByIdWithFullDetails(@Param("id") Long id);

    @Query("SELECT a FROM Application a " +
           "LEFT JOIN FETCH a.job " +
           "LEFT JOIN FETCH a.applicantProfile " +
           "WHERE a.job.id = :jobId " +
           "ORDER BY a.aiScore DESC NULLS LAST")
    List<Application> findByJobIdWithDetailsOrderedByScore(@Param("jobId") Long jobId);

    // ========== Recherche spécifique recruteur ==========

    // Nouvelles candidatures non lues
    @Query("""
        SELECT a FROM Application a
        WHERE a.job.recruiterProfile.id = :recruiterId
          AND a.status = 'PENDING'
          AND a.appliedAt >= :since
        ORDER BY a.appliedAt DESC
    """)
    List<Application> findNewApplicationsForRecruiter(
        @Param("recruiterId") Long recruiterId,
        @Param("since") LocalDateTime since
    );

    // Candidatures avec entretien planifié
    @Query("SELECT a FROM Application a WHERE a.interview IS NOT NULL AND a.job.recruiterProfile.id = :recruiterId")
    List<Application> findApplicationsWithInterviewForRecruiter(@Param("recruiterId") Long recruiterId);

    // ========== Mise à jour en masse ==========

    @Modifying
    @Query("UPDATE Application a SET a.status = :newStatus WHERE a.id IN :ids")
    int updateStatusBatch(@Param("ids") List<Long> ids, @Param("newStatus") ApplicationStatus newStatus);

    @Modifying
    @Query("UPDATE Application a SET a.aiScore = :score, a.aiAnalysis = :analysis, a.aiProcessedAt = :processedAt WHERE a.id = :id")
    int updateAiAnalysis(
        @Param("id") Long id,
        @Param("score") Double score,
        @Param("analysis") String analysis,
        @Param("processedAt") LocalDateTime processedAt
    );

    // ========== Recherche pour candidat ==========

    // Applications actives du candidat (non rejetées/retirées)
    @Query("""
        SELECT a FROM Application a
        WHERE a.applicantProfile.id = :applicantId
          AND a.status NOT IN ('REJECTED', 'WITHDRAWN')
        ORDER BY a.appliedAt DESC
    """)
    List<Application> findActiveApplicationsByApplicant(@Param("applicantId") Long applicantId);

    // Vérifier si le candidat peut encore postuler (limite par période)
    @Query("""
        SELECT COUNT(a) FROM Application a
        WHERE a.applicantProfile.id = :applicantId
          AND a.appliedAt >= :since
    """)
    long countRecentApplicationsByApplicant(
        @Param("applicantId") Long applicantId,
        @Param("since") LocalDateTime since
    );

    // ========== Analytics ==========

    // Taux de conversion par job
    @Query("""
        SELECT NEW map(
            j.id as jobId,
            j.title as jobTitle,
            COUNT(a) as totalApplications,
            SUM(CASE WHEN a.status = 'ACCEPTED' THEN 1 ELSE 0 END) as acceptedCount,
            AVG(a.aiScore) as avgScore
        )
        FROM Application a
        JOIN a.job j
        WHERE j.recruiterProfile.id = :recruiterId
        GROUP BY j.id, j.title
    """)
    List<Map<String, Object>> getConversionRatesByRecruiter(@Param("recruiterId") Long recruiterId);

    // Top candidats tous jobs confondus pour un recruteur
    @Query("""
        SELECT a FROM Application a
        WHERE a.job.recruiterProfile.id = :recruiterId
          AND a.aiScore IS NOT NULL
          AND a.status IN ('PENDING', 'REVIEWED', 'SHORTLISTED')
        ORDER BY a.aiScore DESC
    """)
    List<Application> findTopCandidatesForRecruiter(@Param("recruiterId") Long recruiterId, Pageable pageable);
}
