package com.recruitment.backend_app.repository;

import com.recruitment.backend_app.model.Job;
import com.recruitment.backend_app.model.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface JobRepository extends JpaRepository<Job, Long> {
    
    Page<Job> findByStatus(Job.Status status, Pageable pageable);
    
    Page<Job> findByRecruiter(User recruiter, Pageable pageable);
    
    @Query("SELECT j FROM Job j WHERE j.status = 'OPEN' AND " +
           "(LOWER(j.title) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(j.description) LIKE LOWER(CONCAT('%', :keyword, '%')))")
    Page<Job> searchByKeyword(@Param("keyword") String keyword, Pageable pageable);
    
    List<Job> findByRecruiterId(Long recruiterId);
}
