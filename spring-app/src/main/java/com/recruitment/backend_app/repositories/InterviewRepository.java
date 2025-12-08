package com.recruitment.backend_app.repositories;

import com.recruitment.backend_app.Models.Application;
import com.recruitment.backend_app.Models.Interview;
import com.recruitment.backend_app.Models.Interview.InterviewStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface InterviewRepository extends JpaRepository<Interview, Long> {
    // ========== BASIC QUERIES ==========

    // Trouver l'entretien d'une candidature
    Optional<Interview> findByApplication(Application application);
    
    Optional<Interview> findByApplicationId(Long applicationId);
    
    boolean existsByApplicationId(Long applicationId);
    
    // ========== QUERIES PAR STATUS ==========
    
    // ⚠️ CORRIGÉ : status est un ENUM, pas String
    Page<Interview> findByStatus(InterviewStatus status, Pageable pageable);
    
    List<Interview> findByStatus(InterviewStatus status);
    
    // Entretiens planifiés uniquement
    List<Interview> findByStatusOrderByScheduledAtAsc(InterviewStatus status);
    
    // ========== QUERIES PAR DATE ==========
    
    // Entretiens dans une période
    @Query("""
        SELECT i FROM Interview i 
        WHERE i.scheduledAt BETWEEN :from AND :to
        ORDER BY i.scheduledAt ASC
    """)
    List<Interview> findScheduledBetween(
        @Param("from") LocalDateTime from, 
        @Param("to") LocalDateTime to
    );
    
    // Entretiens à venir (à partir d'une date)
    @Query("""
        SELECT i FROM Interview i 
        WHERE i.scheduledAt >= :from 
        ORDER BY i.scheduledAt ASC
    """)
    List<Interview> findUpcomingFrom(@Param("from") LocalDateTime from);
    
    // Entretiens à venir (depuis maintenant)
    @Query("""
        SELECT i FROM Interview i
        WHERE i.scheduledAt >= CURRENT_TIMESTAMP
        AND i.status = com.recruitment.entity.Interview.InterviewStatus.SCHEDULED
        ORDER BY i.scheduledAt ASC
    """)
    List<Interview> findUpcomingInterviews();
    
    // Entretiens passés non complétés
    @Query("""
        SELECT i FROM Interview i
        WHERE i.scheduledAt < CURRENT_TIMESTAMP
        AND i.status = com.recruitment.entity.Interview.InterviewStatus.SCHEDULED
        ORDER BY i.scheduledAt DESC
    """)
    List<Interview> findOverdueInterviews();
    
    // ========== QUERIES PAR RECRUITER ==========
    
    // Entretiens d'un recruteur
    @Query("""
        SELECT i FROM Interview i
        JOIN i.application a
        JOIN a.job j
        WHERE j.recruiterProfile.id = :recruiterId
        ORDER BY i.scheduledAt ASC
    """)
    List<Interview> findByRecruiterId(@Param("recruiterId") Long recruiterId);
    
    // Entretiens à venir d'un recruteur
    @Query("""
        SELECT i FROM Interview i
        JOIN i.application a
        JOIN a.job j
        WHERE j.recruiterProfile.id = :recruiterId
        AND i.scheduledAt >= CURRENT_TIMESTAMP
        AND i.status = com.recruitment.entity.Interview.InterviewStatus.SCHEDULED
        ORDER BY i.scheduledAt ASC
    """)
    List<Interview> findUpcomingByRecruiterId(@Param("recruiterId") Long recruiterId);
    
    // ========== QUERIES PAR APPLICANT ==========
    
    // Entretiens d'un candidat
    @Query("""
        SELECT i FROM Interview i
        JOIN i.application a
        WHERE a.applicantProfile.id = :applicantId
        ORDER BY i.scheduledAt DESC
    """)
    List<Interview> findByApplicantId(@Param("applicantId") Long applicantId);
    
    // Entretiens à venir d'un candidat
    @Query("""
        SELECT i FROM Interview i
        JOIN i.application a
        WHERE a.applicantProfile.id = :applicantId
        AND i.scheduledAt >= CURRENT_TIMESTAMP
        AND i.status = com.recruitment.entity.Interview.InterviewStatus.SCHEDULED
        ORDER BY i.scheduledAt ASC
    """)
    List<Interview> findUpcomingByApplicantId(@Param("applicantId") Long applicantId);
    // ========== STATISTICS (simple counts) ==========

    // Statistiques d'un recruteur (simple count)
    @Query("""
        SELECT COUNT(i) FROM Interview i
        JOIN i.application a
        JOIN a.job j
        WHERE j.recruiterProfile.id = :recruiterId
    """)
    long countAllByRecruiter(@Param("recruiterId") Long recruiterId);

    // Compter entretiens par status
    long countByStatus(InterviewStatus status);
    
    // Entretiens aujourd'hui
    @Query("""
        SELECT COUNT(i) FROM Interview i
        WHERE CAST(i.scheduledAt AS date) = CAST(CURRENT_TIMESTAMP AS date)
    """)
    long countInterviewsToday();
    
    // ========== REMINDERS ==========
    
    // Entretiens dans les prochaines X heures (pour rappels)
    @Query("""
        SELECT i FROM Interview i
        WHERE i.scheduledAt BETWEEN CURRENT_TIMESTAMP AND :endTime
        AND i.status = com.recruitment.entity.Interview.InterviewStatus.SCHEDULED
        ORDER BY i.scheduledAt ASC
    """)
    List<Interview> findInterviewsForReminder(@Param("endTime") LocalDateTime endTime);
    
    // ========== UPDATES ==========
    
    // Changer le status
    @Modifying
    @Query("UPDATE Interview i SET i.status = :status WHERE i.id = :id")
    void updateStatus(@Param("id") Long id, @Param("status") InterviewStatus status);
    
    // Reprogrammer un entretien
    @Modifying
    @Query("UPDATE Interview i SET i.scheduledAt = :newDate, i.status = :status WHERE i.id = :id")
    void reschedule(@Param("id") Long id, @Param("newDate") LocalDateTime newDate, @Param("status") InterviewStatus status);
    
    // Ajouter des notes
    @Modifying
    @Query("UPDATE Interview i SET i.notes = :notes WHERE i.id = :id")
    void updateNotes(@Param("id") Long id, @Param("notes") String notes);
    
    // Marquer comme complété
    @Modifying
    @Query("UPDATE Interview i SET i.status = com.recruitment.entity.Interview.InterviewStatus.COMPLETED WHERE i.id = :id")
    void markAsCompleted(@Param("id") Long id);
    
    // ========== DELETE ==========
    
    // Supprimer par application
    void deleteByApplication(Application application);
    
    // ========== ADMIN QUERIES ==========
    
    // Total entretiens
    @Query("SELECT COUNT(i) FROM Interview i")
    long countAllInterviews();
    
    // Entretiens dans une période (admin)
    @Query("""
        SELECT COUNT(i) FROM Interview i
        WHERE i.scheduledAt BETWEEN :startDate AND :endDate
    """)
    long countInterviewsInPeriod(
        @Param("startDate") LocalDateTime startDate,
        @Param("endDate") LocalDateTime endDate
    );
}