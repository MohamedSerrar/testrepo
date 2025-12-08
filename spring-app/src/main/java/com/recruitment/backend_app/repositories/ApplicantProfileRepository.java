package com.recruitment.repositories;

import com.recruitment.backend_app.Models.ApplicantProfile;
import com.recruitment.backend_app.Models.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface ApplicantProfileRepository extends JpaRepository<ApplicantProfile, Long> {
    
    // ========== Recherche par User ==========
    Optional<ApplicantProfile> findByUser(User user);
    
    Optional<ApplicantProfile> findByUserId(Long userId);
    
    boolean existsByUserId(Long userId);
    
    // ========== Recherche par adresse ==========
    List<ApplicantProfile> findByAddress(String address);
    
    Page<ApplicantProfile> findByAddressContainingIgnoreCase(String address, Pageable pageable);
    
    // ========== Recherche par nom ==========
    Page<ApplicantProfile> findByFullNameContainingIgnoreCase(String name, Pageable pageable);
    
    // ========== Recherche par téléphone ==========
    Optional<ApplicantProfile> findByPhone(String phone);
    
    // ========== Recherche par date de naissance ==========
    List<ApplicantProfile> findByBirthDateBetween(LocalDate startDate, LocalDate endDate);
    
    // ========== Recherche multicritère avec mot-clé ==========
    @Query("SELECT a FROM ApplicantProfile a WHERE " +
           "LOWER(a.fullName) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(a.bio) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(a.address) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    Page<ApplicantProfile> searchByKeyword(@Param("keyword") String keyword, Pageable pageable);
    
    // ========== Recherche avec profils complets ==========
    @Query("SELECT a FROM ApplicantProfile a WHERE a.bio IS NOT NULL AND a.phone IS NOT NULL")
    Page<ApplicantProfile> findCompleteProfiles(Pageable pageable);
    
    // ========== Recherche par LinkedIn ==========
    List<ApplicantProfile> findByLinkedinUrlIsNotNull();
    
    @Query("SELECT a FROM ApplicantProfile a WHERE a.linkedinUrl IS NOT NULL")
    Page<ApplicantProfile> findProfilesWithLinkedIn(Pageable pageable);
    
    // ========== Statistiques ==========
    @Query("SELECT COUNT(a) FROM ApplicantProfile a WHERE a.bio IS NOT NULL")
    long countProfilesWithBio();
    
    @Query("SELECT COUNT(a) FROM ApplicantProfile a WHERE a.linkedinUrl IS NOT NULL")
    long countProfilesWithLinkedIn();
    
    // ========== Recherche par date de création ==========
    List<ApplicantProfile> findByCreatedAtAfter(LocalDate date);
    
    @Query("SELECT a FROM ApplicantProfile a WHERE DATE(a.createdAt) = :date")
    List<ApplicantProfile> findByCreatedAtDate(@Param("date") LocalDate date);
    
    // ========== Recherche avec nombre de CVs ==========
    @Query("SELECT a FROM ApplicantProfile a LEFT JOIN FETCH a.cvs WHERE a.id = :id")
    Optional<ApplicantProfile> findByIdWithCvs(@Param("id") Long id);
    
    @Query("SELECT a FROM ApplicantProfile a WHERE SIZE(a.cvs) > 0")
    Page<ApplicantProfile> findProfilesWithCvs(Pageable pageable);
    
    // ========== Recherche avec nombre de candidatures ==========
    @Query("SELECT a FROM ApplicantProfile a LEFT JOIN FETCH a.applications WHERE a.id = :id")
    Optional<ApplicantProfile> findByIdWithApplications(@Param("id") Long id);
    
    @Query("SELECT a FROM ApplicantProfile a WHERE SIZE(a.applications) >= :minApplications")
    Page<ApplicantProfile> findByMinApplicationCount(@Param("minApplications") int minApplications, Pageable pageable);
    
    // ========== Candidats actifs (avec candidatures récentes) ==========
    @Query("SELECT DISTINCT a FROM ApplicantProfile a " +
           "JOIN a.applications app " +
           "WHERE app.createdAt >= :sinceDate")
    Page<ApplicantProfile> findActiveApplicants(@Param("sinceDate") LocalDate sinceDate, Pageable pageable);
}