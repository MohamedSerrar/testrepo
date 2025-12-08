package com.recruitment.backend_app.repository;

import com.recruitment.backend_app.model.Application;
import com.recruitment.backend_app.model.Job;
import com.recruitment.backend_app.model.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface ApplicationRepository extends JpaRepository<Application, Long> {
    
    Page<Application> findByApplicant(User applicant, Pageable pageable);
    
    Page<Application> findByJob(Job job, Pageable pageable);

    List<Application> findAllByJob(Job job);
    
    Page<Application> findByJobRecruiterId(Long recruiterId, Pageable pageable);
    
    Optional<Application> findByApplicantIdAndJobId(Long applicantId, Long jobId);
    
    boolean existsByApplicantIdAndJobId(Long applicantId, Long jobId);
    
    long countByJobId(Long jobId);
}
