package com.recruitment.repositories;

import com.recruitment.backend_app.Models.CV;
import com.recruitment.backend_app.Models.ApplicantProfile;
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
public interface CVRepository extends JpaRepository<CV, Long> {
    
    // ========== Recherche par ApplicantProfile ==========
    List<CV> findByApplicantProfile(ApplicantProfile applicantProfile);
    
    List<CV> findByApplicantProfileId(Long applicantProfileId);
    
    Optional<CV> findByIdAndApplicantProfile(Long id, ApplicantProfile applicantProfile);
    
    // ========== CV Principal ==========
    Optional<CV> findByApplicantProfileAndIsPrimaryTrue(ApplicantProfile applicantProfile);
    
    Optional<CV> findByApplicantProfileIdAndIsPrimaryTrue(Long applicantProfileId);
    
    // Tous les CVs principaux (pour stats)
    List<CV> findByIsPrimaryTrue();
    
    // ========== Recherche par nom de fichier ==========
    List<CV> findByFileName(String fileName);
    
    List<CV> findByFileNameContainingIgnoreCase(String fileName);
    
    Optional<CV> findByApplicantProfileAndFileName(ApplicantProfile applicantProfile, String fileName);
    
    // ========== Recherche par taille de fichier ==========
    List<CV> findByFileSizeGreaterThan(Long minSize);
    
    List<CV> findByFileSizeBetween(Long minSize, Long maxSize);
    
    // ========== Recherche par données parsées ==========
    // Note: parsedData est String (JSON), pas un enum
    @Query("SELECT c FROM CV c WHERE c.parsedData IS NOT NULL")
    List<CV> findParsedCVs();
    
    @Query("SELECT c FROM CV c WHERE c.parsedData IS NOT NULL")
    Page<CV> findParsedCVs(Pageable pageable);
    
    @Query("SELECT c FROM CV c WHERE c.parsedData IS NULL")
    List<CV> findUnparsedCVs();
    
    // Recherche dans les données JSON (PostgreSQL)
    @Query(value = "SELECT * FROM cvs WHERE parsed_data::text ILIKE %:keyword%", 
           nativeQuery = true)
    List<CV> searchInParsedData(@Param("keyword") String keyword);
    
    // ========== Recherche par date d'upload ==========
    List<CV> findByUploadedAtAfter(LocalDateTime date);
    
    List<CV> findByUploadedAtBetween(LocalDateTime startDate, LocalDateTime endDate);
    
    @Query("SELECT c FROM CV c WHERE DATE(c.uploadedAt) = DATE(:date)")
    List<CV> findByUploadedAtDate(@Param("date") LocalDateTime date);
    
    // ========== Statistiques ==========
    long countByApplicantProfile(ApplicantProfile applicantProfile);
    
    long countByApplicantProfileId(Long applicantProfileId);
    
    @Query("SELECT COUNT(c) FROM CV c WHERE c.parsedData IS NOT NULL")
    long countParsedCVs();
    
    @Query("SELECT COUNT(c) FROM CV c WHERE c.isPrimary = true")
    long countPrimaryCVs();
    
    // ========== Requêtes avec Applications ==========
    @Query("SELECT c FROM CV c LEFT JOIN FETCH c.applications WHERE c.id = :id")
    Optional<CV> findByIdWithApplications(@Param("id") Long id);
    
    @Query("SELECT c FROM CV c WHERE SIZE(c.applications) > 0")
    List<CV> findCVsWithApplications();
    
    @Query("SELECT c FROM CV c WHERE SIZE(c.applications) = 0")
    List<CV> findUnusedCVs();
    
    // ========== Requêtes combinées pour optimisation ==========
    @Query("SELECT c FROM CV c " +
           "LEFT JOIN FETCH c.applicantProfile " +
           "WHERE c.id = :id")
    Optional<CV> findByIdWithProfile(@Param("id") Long id);
    
    @Query("SELECT c FROM CV c " +
           "LEFT JOIN FETCH c.applicantProfile ap " +
           "LEFT JOIN FETCH ap.user " +
           "WHERE c.id = :id")
    Optional<CV> findByIdWithProfileAndUser(@Param("id") Long id);
    
    // ========== Top CVs par candidat ==========
    @Query("SELECT c FROM CV c " +
           "WHERE c.applicantProfile.id = :applicantProfileId " +
           "ORDER BY c.isPrimary DESC, c.uploadedAt DESC")
    List<CV> findByApplicantProfileIdOrderByPrimaryAndDate(@Param("applicantProfileId") Long applicantProfileId);
    
    // ========== Recherche avancée ==========
    @Query("SELECT c FROM CV c " +
           "WHERE c.applicantProfile.id = :applicantProfileId " +
           "AND c.fileSize <= :maxSize " +
           "ORDER BY c.uploadedAt DESC")
    List<CV> findRecentCVsByApplicantAndMaxSize(
        @Param("applicantProfileId") Long applicantProfileId,
        @Param("maxSize") Long maxSize
    );
    
    // ========== Validation et nettoyage ==========
    @Query("SELECT c FROM CV c " +
           "WHERE c.uploadedAt < :expirationDate " +
           "AND SIZE(c.applications) = 0")
    List<CV> findExpiredUnusedCVs(@Param("expirationDate") LocalDateTime expirationDate);
    
    // Vérifier l'unicité du nom de fichier par candidat
    boolean existsByApplicantProfileAndFileName(ApplicantProfile applicantProfile, String fileName);
    
    boolean existsByApplicantProfileIdAndFileName(Long applicantProfileId, String fileName);
    
    // ========== Pagination ==========
    Page<CV> findByApplicantProfileId(Long applicantProfileId, Pageable pageable);
    
    @Query("SELECT c FROM CV c " +
           "WHERE LOWER(c.fileName) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    Page<CV> searchByFileName(@Param("keyword") String keyword, Pageable pageable);
}