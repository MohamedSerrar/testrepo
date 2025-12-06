package com.yourcompany.recruitment.repositories;

import com.yourcompany.recruitment.entities.User;
import com.yourcompany.recruitment.common.enums.Role;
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
public interface UserRepository extends JpaRepository<User, Long> {
    
    // ============= Basic Finders =============
    
    Optional<User> findByEmail(String email);
    
    boolean existsByEmail(String email);
    
    List<User> findByRole(Role role);
    
    Page<User> findByRole(Role role, Pageable pageable);
    
    // ============= Active Users =============
    
    @Query("SELECT u FROM User u WHERE u.isActive = true")
    List<User> findAllActiveUsers();
    
    @Query("SELECT u FROM User u WHERE u.isActive = true")
    Page<User> findAllActiveUsers(Pageable pageable);
    
    @Query("SELECT u FROM User u WHERE u.role = :role AND u.isActive = true")
    List<User> findActiveUsersByRole(@Param("role") Role role);
    
    @Query("SELECT u FROM User u WHERE u.role = :role AND u.isActive = true")
    Page<User> findActiveUsersByRole(@Param("role") Role role, Pageable pageable);
    
    // ============= Search =============
    
    @Query("SELECT u FROM User u WHERE LOWER(u.firstName) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
           "OR LOWER(u.lastName) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
           "OR LOWER(u.email) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    Page<User> searchUsers(@Param("keyword") String keyword, Pageable pageable);
    
    // ============= Statistics =============
    
    @Query("SELECT COUNT(u) FROM User u WHERE u.role = :role")
    long countByRole(@Param("role") Role role);
    
    @Query("SELECT COUNT(u) FROM User u WHERE u.isActive = true")
    long countActiveUsers();
    
    // ============= Updates =============
    
    @Modifying
    @Query("UPDATE User u SET u.isActive = :active WHERE u.id = :id")
    void updateActiveStatus(@Param("id") Long id, @Param("active") boolean active);
    
    @Modifying
    @Query("UPDATE User u SET u.isActive = false WHERE u.id = :id")
    void deactivateUser(@Param("id") Long id);
    
    // ============= Projections & Optimizations =============
    
    @Query("SELECT u.email FROM User u WHERE u.role = :role")
    List<String> findEmailsByRole(@Param("role") Role role);
    
    @Query("SELECT u.email FROM User u WHERE u.role = 'RECRUITER'")
    List<String> findAllRecruiterEmails();
    
    @Query("SELECT u.email FROM User u WHERE u.role = 'APPLICANT'")
    List<String> findAllApplicantEmails();
    
    // ============= Projection Interface =============
    
    interface UserBasicInfo {
        Long getId();
        String getFirstName();
        String getLastName();
        String getEmail();
        Role getRole();
        Boolean getIsActive();
    }
    
    @Query("SELECT u.id AS id, u.firstName AS firstName, u.lastName AS lastName, " +
           "u.email AS email, u.role AS role, u.isActive AS isActive FROM User u")
    List<UserBasicInfo> findAllBasicInfo();
    
    @Query("SELECT u.id AS id, u.firstName AS firstName, u.lastName AS lastName, " +
           "u.email AS email, u.role AS role, u.isActive AS isActive FROM User u WHERE u.role = :role")
    List<UserBasicInfo> findBasicInfoByRole(@Param("role") Role role);
}