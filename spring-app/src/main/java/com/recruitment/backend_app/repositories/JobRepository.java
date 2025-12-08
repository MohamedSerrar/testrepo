package com.recruitment.repositories;

import com.recruitment.backend_app.Models.Job;
import com.recruitment.backend_app.Models.Job.JobStatus;
import com.recruitment.backend_app.Models.RecruiterProfile;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface JobRepository extends JpaRepository<Job, Long> {
    
    // ========== Recherche par Recruteur ==========
    Page<Job> findByRecruiterProfile(RecruiterProfile recruiterProfile, Pageable pageable);
    
    List<Job> findByRecruiterProfile(RecruiterProfile recruiterProfile);
    
    Page<Job> findByRecruiterProfileId(Long recruiterProfileId, Pageable pageable);
    
    List<Job> findByRecruiterProfileId(Long recruiterProfileId);
    
    // ========== Recherche par Status (ENUM, pas String) ==========
    Page<Job> findByStatus(JobStatus status, Pageable pageable);
    
    List<Job> findByStatus(JobStatus status);
    
    long countByStatus(JobStatus status);
    
    // Jobs ouverts uniquement (le plus fréquent)
    Page<Job> findByStatusOrderByCreatedAtDesc(JobStatus status, Pageable pageable);
    
    // ========== Recherche par Location ==========
    Page<Job> findByLocationContainingIgnoreCase(String location, Pageable pageable);
    
    List<Job> findByLocation(String location);
    
    // ========== Recherche par Contract Type ==========
    Page<Job> findByContractType(String contractType, Pageable pageable);
    
    List<Job> findByContractType(String contractType);
    
    // ========== Recherche par Titre ==========
    Page<Job> findByTitleContainingIgnoreCase(String title, Pageable pageable);
    
    List<Job> findByTitleContainingIgnoreCase(String title);
    
    // ========== Recherche par Salaire ==========
    List<Job> findBySalaryMinGreaterThanEqual(Integer minSalary);
    
    List<Job> findBySalaryMaxLessThanEqual(Integer maxSalary);
    
    @Query("SELECT j FROM Job j WHERE j.salaryMin >= :minSalary AND j.salaryMax <= :maxSalary")
    List<Job> findBySalaryRange(@Param("minSalary") Integer minSalary, 
                                 @Param("maxSalary") Integer maxSalary);
    
    // ========== Recherche par Expérience Requise ==========
    List<Job> findByExperienceYearsLessThanEqual(Integer maxExperience);
    
    Page<Job> findByExperienceYearsBetween(Integer minExp, Integer maxExp, Pageable pageable);
    
    // ========== Recherche Avancée (Corrigée) ==========
    @Query("""
        SELECT j FROM Job j
        WHERE (:keyword IS NULL OR 
               LOWER(j.title) LIKE LOWER(CONCAT('%', :keyword, '%')) OR 
               LOWER(j.description) LIKE LOWER(CONCAT('%', :keyword, '%')))
          AND (:location IS NULL OR 
               LOWER(j.location) LIKE LOWER(CONCAT('%', :location, '%')))
          AND (:contractType IS NULL OR j.contractType = :contractType)
          AND (:status IS NULL OR j.status = :status)
        ORDER BY j.createdAt DESC
    """)
    Page<Job> advancedSearch(
        @Param("keyword") String keyword,
        @Param("location") String location,
        @Param("contractType") String contractType,
        @Param("status") JobStatus status,
        Pageable pageable
    );
    
    // ========== Recherche dans Requirements JSON ==========
    @Query(value = "SELECT * FROM jobs WHERE requirements::text ILIKE %:skill%", 
           nativeQuery = true)
    List<Job> findBySkillInRequirements(@Param("skill") String skill);
    
    @Query(value = "SELECT * FROM jobs WHERE requirements::text ILIKE %:skill% " +
                   "AND status = CAST(:status AS text)", 
           nativeQuery = true)
    Page<Job> findOpenJobsBySkill(@Param("skill") String skill, 
                                   @Param("status") String status,
                                   Pageable pageable);
    
    // ========== Recherche par Date ==========
    List<Job> findByCreatedAtAfter(LocalDateTime date);
    
    List<Job> findByCreatedAtBetween(LocalDateTime startDate, LocalDateTime endDate);
    
    @Query("SELECT j FROM Job j WHERE DATE(j.createdAt) = DATE(:date)")
    List<Job> findByCreatedAtDate(@Param("date") LocalDateTime date);
    
    // Jobs avec deadline
    List<Job> findByDeadlineIsNotNull();
    
    @Query("SELECT j FROM Job j WHERE j.deadline >= :now AND j.status = :status")
    List<Job> findActiveJobsWithDeadline(@Param("now") LocalDateTime now, 
                                         @Param("status") JobStatus status);
    
    // Jobs expirés
    @Query("SELECT j FROM Job j WHERE j.deadline < :now AND j.status = 'OPEN'")
    List<Job> findExpiredOpenJobs(@Param("now") LocalDateTime now);
    
    // ========== Statistiques par Recruteur ==========
    long countByRecruiterProfile(RecruiterProfile recruiterProfile);
    
    long countByRecruiterProfileId(Long recruiterProfileId);
    
    @Query("SELECT COUNT(j) FROM Job j WHERE j.recruiterProfile.id = :id AND j.status = :status")
    long countByRecruiterProfileIdAndStatus(@Param("id") Long recruiterProfileId, 
                                            @Param("status") JobStatus status);
    
    // ========== Jobs Populaires ==========
    // Note: Votre entité n'a pas de champ "views"
    // Si vous voulez tracker les vues, ajoutez un champ dans l'entité
    // Sinon, on peut trier par nombre de candidatures
    
    @Query("SELECT j FROM Job j " +
           "LEFT JOIN j.applications a " +
           "GROUP BY j.id " +
           "ORDER BY COUNT(a) DESC")
    List<Job> findMostPopularJobs(Pageable pageable);
    
    @Query("SELECT j FROM Job j WHERE j.status = :status " +
           "ORDER BY j.createdAt DESC")
    List<Job> findRecentJobs(@Param("status") JobStatus status, Pageable pageable);
    
    // ========== Recherche avec Applications ==========
    @Query("SELECT j FROM Job j LEFT JOIN FETCH j.applications WHERE j.id = :id")
    Optional<Job> findByIdWithApplications(@Param("id") Long id);
    
    @Query("SELECT j FROM Job j WHERE SIZE(j.applications) >= :minApplications")
    List<Job> findJobsWithMinApplications(@Param("minApplications") int minApplications);
    
    @Query("SELECT j FROM Job j WHERE SIZE(j.applications) = 0 AND j.status = :status")
    List<Job> findJobsWithoutApplications(@Param("status") JobStatus status);
    
    // ========== Optimisation avec JOIN FETCH ==========
    @Query("SELECT j FROM Job j " +
           "LEFT JOIN FETCH j.recruiterProfile " +
           "WHERE j.id = :id")
    Optional<Job> findByIdWithRecruiter(@Param("id") Long id);
    
    @Query("SELECT j FROM Job j " +
           "LEFT JOIN FETCH j.recruiterProfile rp " +
           "LEFT JOIN FETCH rp.user " +
           "WHERE j.id = :id")
    Optional<Job> findByIdWithRecruiterAndUser(@Param("id") Long id);
    
    @Query("SELECT DISTINCT j FROM Job j " +
           "LEFT JOIN FETCH j.applications " +
           "WHERE j.recruiterProfile.id = :recruiterId " +
           "ORDER BY j.createdAt DESC")
    List<Job> findByRecruiterProfileIdWithApplications(@Param("recruiterId") Long recruiterId);
    
    // ========== Recherche Multi-critères ==========
    @Query("SELECT j FROM Job j WHERE " +
           "j.status = :status " +
           "AND (:location IS NULL OR LOWER(j.location) LIKE LOWER(CONCAT('%', :location, '%'))) " +
           "AND (:minSalary IS NULL OR j.salaryMin >= :minSalary) " +
           "AND (:contractType IS NULL OR j.contractType = :contractType) " +
           "ORDER BY j.createdAt DESC")
    Page<Job> filterJobs(
        @Param("status") JobStatus status,
        @Param("location") String location,
        @Param("minSalary") Integer minSalary,
        @Param("contractType") String contractType,
        Pageable pageable
    );
    
    // ========== Jobs Recommandés ==========
    @Query("SELECT j FROM Job j WHERE " +
           "j.status = 'OPEN' " +
           "AND j.experienceYears <= :candidateExperience " +
           "AND (:location IS NULL OR j.location = :location) " +
           "ORDER BY j.createdAt DESC")
    Page<Job> findRecommendedJobs(
        @Param("candidateExperience") Integer candidateExperience,
        @Param("location") String location,
        Pageable pageable
    );
    
    // ========== Statistiques Globales ==========
    @Query("SELECT COUNT(j) FROM Job j WHERE j.status = 'OPEN'")
    long countOpenJobs();
    
    @Query("SELECT COUNT(j) FROM Job j WHERE j.createdAt >= :since")
    long countJobsCreatedSince(@Param("since") LocalDateTime since);
    
    @Query("SELECT j.contractType, COUNT(j) FROM Job j " +
           "WHERE j.status = 'OPEN' " +
           "GROUP BY j.contractType")
    List<Object[]> countJobsByContractType();
    
    @Query("SELECT j.location, COUNT(j) FROM Job j " +
           "WHERE j.status = 'OPEN' " +
           "GROUP BY j.location " +
           "ORDER BY COUNT(j) DESC")
    List<Object[]> countJobsByLocation();
    
    // ========== Validation ==========
    boolean existsByIdAndRecruiterProfile(Long jobId, RecruiterProfile recruiterProfile);
    
    boolean existsByIdAndRecruiterProfileId(Long jobId, Long recruiterProfileId);
    
    // ========== Recherche Simple pour Candidats ==========
    @Query("SELECT j FROM Job j WHERE j.status = 'OPEN' " +
           "ORDER BY j.createdAt DESC")
    Page<Job> findAllOpenJobs(Pageable pageable);
    
    @Query("SELECT j FROM Job j WHERE " +
           "j.status = 'OPEN' " +
           "AND (LOWER(j.title) LIKE LOWER(CONCAT('%', :query, '%')) " +
           "     OR LOWER(j.description) LIKE LOWER(CONCAT('%', :query, '%'))) " +
           "ORDER BY j.createdAt DESC")
    Page<Job> searchOpenJobs(@Param("query") String query, Pageable pageable);
}