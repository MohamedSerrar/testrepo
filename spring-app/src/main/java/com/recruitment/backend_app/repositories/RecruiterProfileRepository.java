package com.recruitment.repositories;

import com.recruitment.backend_app.Models.RecruiterProfile;
import com.recruitment.backend_app.Models.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.List;

@Repository
public interface RecruiterProfileRepository extends JpaRepository<RecruiterProfile, Long> {

    // ================= BASIC FINDERS =================

    Optional<RecruiterProfile> findByUser(User user);

    Optional<RecruiterProfile> findByUserId(Long userId);

    boolean existsByUserId(Long userId);

    List<RecruiterProfile> findByCompanyName(String companyName);

    // ================= SEARCH WITH PAGINATION =================

    @Query("SELECT rp FROM RecruiterProfile rp WHERE " +
            "LOWER(rp.companyName) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
            "LOWER(rp.sector) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
            "LOWER(rp.description) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    Page<RecruiterProfile> searchByKeyword(@Param("keyword") String keyword, Pageable pageable);

    Page<RecruiterProfile> findByCompanyNameContainingIgnoreCase(String name, Pageable pageable);

    // ================= FILTER BY ATTRIBUTES =================

    List<RecruiterProfile> findBySector(String sector);
    Page<RecruiterProfile> findBySector(String sector, Pageable pageable);

    Page<RecruiterProfile> findByLocationContaining(String location, Pageable pageable);

    Page<RecruiterProfile> findByCompanySize(String size, Pageable pageable);

    // ================= MULTI-FILTER ADVANCED SEARCH =================

    @Query("""
        SELECT rp FROM RecruiterProfile rp
        WHERE (:keyword IS NULL OR LOWER(rp.companyName) LIKE LOWER(CONCAT('%', :keyword, '%'))
            OR LOWER(rp.description) LIKE LOWER(CONCAT('%', :keyword, '%')))
        AND (:sector IS NULL OR rp.sector = :sector)
        AND (:location IS NULL OR rp.location LIKE CONCAT('%', :location, '%'))
        AND (:size IS NULL OR rp.companySize = :size)
    """)
    Page<RecruiterProfile> advancedSearch(
            @Param("keyword") String keyword,
            @Param("sector") String sector,
            @Param("location") String location,
            @Param("size") String size,
            Pageable pageable
    );

    // ================= STATS =================

    @Query("SELECT COUNT(rp) FROM RecruiterProfile rp")
    long countAllRecruiters();

    @Query("SELECT rp.sector, COUNT(rp) FROM RecruiterProfile rp GROUP BY rp.sector")
    List<Object[]> countBySectorGrouped();

    @Query("SELECT rp.companySize, COUNT(rp) FROM RecruiterProfile rp GROUP BY rp.companySize")
    List<Object[]> countByCompanySizeGrouped();

    @Query("SELECT COUNT(DISTINCT rp.sector) FROM RecruiterProfile rp")
    long countDistinctSectors();

    // ================= UPDATES =================

    @Modifying
    @Query("UPDATE RecruiterProfile rp SET rp.logoUrl = :logoUrl WHERE rp.id = :id")
    void updateLogoUrl(@Param("id") Long id, @Param("logoUrl") String logoUrl);

    @Modifying
    @Query("UPDATE RecruiterProfile rp SET rp.description = :description WHERE rp.id = :id")
    void updateDescription(@Param("id") Long id, @Param("description") String description);

    @Modifying
    @Query("UPDATE RecruiterProfile rp SET rp.websiteUrl = :websiteUrl WHERE rp.id = :id")
    void updateWebsiteUrl(@Param("id") Long id, @Param("websiteUrl") String websiteUrl);

    // ================= PROJECTIONS =================

    interface RecruiterBasicInfo {
        Long getId();
        String getCompanyName();
        String getSector();
        String getLocation();
        String getLogoUrl();
    }

    @Query("SELECT rp.id AS id, rp.companyName AS companyName, rp.sector AS sector, " +
            "rp.location AS location, rp.logoUrl AS logoUrl FROM RecruiterProfile rp")
    List<RecruiterBasicInfo> findAllBasicInfo();

    @Query("SELECT rp.id AS id, rp.companyName AS companyName, rp.sector AS sector, " +
            "rp.location AS location, rp.logoUrl AS logoUrl FROM RecruiterProfile rp " +
            "WHERE rp.sector = :sector")
    List<RecruiterBasicInfo> findBasicInfoBySector(@Param("sector") String sector);

    Page<RecruiterBasicInfo> findAllBy(Pageable pageable);

    // ================= TOP RECRUITERS =================

    @Query("""
        SELECT rp FROM RecruiterProfile rp
        LEFT JOIN rp.jobs j
        GROUP BY rp.id
        ORDER BY COUNT(j) DESC
    """)
    List<RecruiterProfile> findTopRecruitersWithMostJobs(Pageable pageable);

    @Query("""
        SELECT rp FROM RecruiterProfile rp
        WHERE EXISTS (SELECT 1 FROM Job j WHERE j.recruiterProfile = rp AND j.status = 'ACTIVE')
    """)
    List<RecruiterProfile> findRecruitersWithActiveJobs();

    @Query("""
        SELECT rp FROM RecruiterProfile rp
        WHERE EXISTS (SELECT 1 FROM Job j WHERE j.recruiterProfile = rp AND j.status = 'ACTIVE')
    """)
    Page<RecruiterProfile> findRecruitersWithActiveJobs(Pageable pageable);
}
