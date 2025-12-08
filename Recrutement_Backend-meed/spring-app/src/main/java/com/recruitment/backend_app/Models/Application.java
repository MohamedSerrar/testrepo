package com.recruitment.backend_app.Models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "applications", 
    indexes = {
        @Index(name = "idx_application_applicant", columnList = "applicant_profile_id"),
        @Index(name = "idx_application_job", columnList = "job_id"),
        @Index(name = "idx_application_status", columnList = "status"),
        @Index(name = "idx_application_ai_score", columnList = "ai_score"),
        @Index(name = "idx_application_applied_at", columnList = "applied_at")
    },
    uniqueConstraints = {
        @UniqueConstraint(name = "uk_application_applicant_job", columnNames = {"applicant_profile_id", "job_id"})
    }
)
@Data
@NoArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Application {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Long id;

    // ========== Relations ==========

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "applicant_profile_id", nullable = false)
    @JsonIgnore
    private ApplicantProfile applicantProfile;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "job_id", nullable = false)
    @JsonIgnore
    private Job job;

    // CV utilisé pour postuler (optionnel)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cv_id")
    @JsonIgnore
    private CV cv;

    // Relations bidirectionnelles
    @OneToOne(mappedBy = "application", cascade = CascadeType.ALL, orphanRemoval = true)
    private Interview interview;

    @OneToMany(mappedBy = "application", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private List<Message> messages = new ArrayList<>();

    // ========== Champs Métier ==========

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private ApplicationStatus status = ApplicationStatus.PENDING;

    @Column(name = "cover_letter", columnDefinition = "TEXT")
    private String coverLetter;

    @Column(name = "applied_at")
    private LocalDateTime appliedAt;

    // ========== Champs IA ==========

    @Column(name = "ai_score")
    private Double aiScore; // Score de matching 0-100

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "ai_analysis", columnDefinition = "jsonb")
    private String aiAnalysis; // {"strengths": [...], "gaps": [...], "recommendations": [...]}

    @Column(name = "ai_processed_at")
    private LocalDateTime aiProcessedAt;

    // ========== Timestamps ==========

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    // ========== Constructeurs ==========

    public Application(ApplicantProfile applicantProfile, Job job, CV cv, String coverLetter) {
        this.applicantProfile = applicantProfile;
        this.job = job;
        this.cv = cv;
        this.coverLetter = coverLetter;
        this.appliedAt = LocalDateTime.now();
    }

    // ========== Méthodes utilitaires ==========

    public void addMessage(Message message) {
        messages.add(message);
        message.setApplication(this);
    }

    public void removeMessage(Message message) {
        messages.remove(message);
        message.setApplication(null);
    }

    public void setInterview(Interview interview) {
        this.interview = interview;
        if (interview != null) {
            interview.setApplication(this);
        }
    }

    // ========== Lifecycle Callbacks ==========

    @PrePersist
    public void prePersist() {
        if (appliedAt == null) {
            appliedAt = LocalDateTime.now();
        }
        if (status == null) {
            status = ApplicationStatus.PENDING;
        }
        validateApplication();
    }

    @PreUpdate
    private void validateApplication() {
        // Vérifier que CV appartient à l'applicant
        if (cv != null && applicantProfile != null && 
            !cv.getApplicantProfile().getId().equals(applicantProfile.getId())) {
            throw new IllegalStateException("CV does not belong to this applicant");
        }
        
        // Vérifier que le job est actif (seulement à la création)
        if (id == null && job != null && job.getStatus() != Job.JobStatus.OPEN) {
            throw new IllegalStateException("Cannot apply to non-open job");
        }
    }

    // ========== Enum Status ==========

    public enum ApplicationStatus {
        PENDING,      // En attente de revue
        REVIEWED,     // Revue par le recruteur
        SHORTLISTED,  // Présélectionné
        INTERVIEW,    // Entretien planifié
        ACCEPTED,     // Accepté
        REJECTED,     // Rejeté
        WITHDRAWN     // Retirée par le candidat
    }
}
