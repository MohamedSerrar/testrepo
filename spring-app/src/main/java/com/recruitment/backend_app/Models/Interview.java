package com.recruitment.backend_app.Models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "interviews", indexes = {
    @Index(name = "idx_interview_application", columnList = "application_id"),
    @Index(name = "idx_interview_scheduled", columnList = "scheduled_at"),
    @Index(name = "idx_interview_status", columnList = "status") // ⚡ Pour filtrer par statut
})
@Data
@NoArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Interview {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Long id;
    
    @EqualsAndHashCode.Include
    @OneToOne
    @JoinColumn(name = "application_id", nullable = false, unique = true)
    @JsonIgnore // ⚡ Évite les boucles infinies
    private Application application;
    
    @Column(name = "scheduled_at", nullable = false)
    private LocalDateTime scheduledAt;
    
    @Column(length = 500) // ⚡ Augmenté pour les URLs longues (Google Meet, Zoom...)
    private String location; // Physical address or video link
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private InterviewStatus status = InterviewStatus.SCHEDULED;
    
    @Column(columnDefinition = "TEXT")
    private String notes; // Notes du recruteur après l'entretien
    
    @Column(name = "duration_minutes") // ⚡ Ajouté pour gérer la durée
    private Integer durationMinutes = 60; // Par défaut 1h
    
    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;
    
    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;
    
    // ⚡ Constructeur utile
    public Interview(Application application, LocalDateTime scheduledAt, String location) {
        this.application = application;
        this.scheduledAt = scheduledAt;
        this.location = location;
    }
    
    // ⚡ Validation métier : empêcher de planifier dans le passé
    @PrePersist
    @PreUpdate
    private void validateScheduledDate() {
        if (scheduledAt != null && scheduledAt.isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("Cannot schedule interview in the past");
        }
    }
    
    public enum InterviewStatus {
        SCHEDULED,      // Planifié
        COMPLETED,      // Terminé
        CANCELLED,      // Annulé
        RESCHEDULED,    // Reporté
        NO_SHOW         // ⚡ Ajouté : candidat absent
    }
}