package com.recruitment.backend_app.repository;

import com.recruitment.backend_app.model.Application;
import com.recruitment.backend_app.model.Interview;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface InterviewRepository extends JpaRepository<Interview, Long> {
    
    List<Interview> findByApplication(Application application);
    
    List<Interview> findByApplicationApplicantId(Long applicantId);
    
    List<Interview> findByApplicationJobRecruiterId(Long recruiterId);

    List<Interview> findByApplicationIn(List<Application> applications);
    
    List<Interview> findByScheduledAtBetween(LocalDateTime start, LocalDateTime end);
    
    List<Interview> findByStatus(Interview.Status status);
}
