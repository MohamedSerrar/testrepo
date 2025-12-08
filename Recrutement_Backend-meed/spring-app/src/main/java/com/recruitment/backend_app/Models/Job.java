package com.recruitment.backend_app.Models;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.hibernate.annotations.Type;
import io.hypersistence.utils.hibernate.type.json.JsonType;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "jobs", indexes = {
    @Index(name = "idx_job_status", columnList = "status"),
    @Index(name = "idx_job_created", columnList = "created_at"),
    @Index(name = "idx_job_recruiter", columnList = "recruiter_profile_id") // ⚡ Ajouté
})
@Data
@NoArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Job {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Long id;
    
    @EqualsAndHashCode.Include // ⚡ Ajouté
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "recruiter_profile_id", nullable = false)
    private RecruiterProfile recruiterProfile;
    
    @NotBlank
    @Column(nullable = false, length = 255)
    private String title;
    
    @Column(columnDefinition = "TEXT")
    private String description;
    
    @Column(length = 100)
    private String location;
    
    @Column(name = "contract_type", length = 50)
    private String contractType; // CDI, CDD, Stage, Freelance
    
    @Positive
    @Column(name = "salary_min")
    private Integer salaryMin;
    
    @Positive
    @Column(name = "salary_max")
    private Integer salaryMax;
    
    @Column(name = "experience_years")
    private Integer experienceYears;
    
    // JSON column for skills, tools, etc.
    @Type(JsonType.class)
    @Column(columnDefinition = "jsonb")
    private String requirements; // {"skills": ["Java", "Spring"], "languages": ["French", "English"]}
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private JobStatus status = JobStatus.OPEN;
    
    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;
    
    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;
    
    @Column(name = "deadline")
    private LocalDateTime deadline;
    
    // Relations
    @OneToMany(mappedBy = "job", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Application> applications = new ArrayList<>();
    
    // ⚡ Méthodes utilitaires pour gérer les relations bidirectionnelles
    public void addApplication(Application application) {
        applications.add(application);
        application.setJob(this);
    }
    
    public void removeApplication(Application application) {
        applications.remove(application);
        application.setJob(null);
    }
    
    // ⚡ Validation métier (optionnel mais recommandé)
    @PrePersist
    @PreUpdate
    private void validateSalary() {
        if (salaryMin != null && salaryMax != null && salaryMin > salaryMax) {
            throw new IllegalArgumentException("salaryMin cannot be greater than salaryMax");
        }
    }
    
    public enum JobStatus {
        OPEN,
        CLOSED,
        FILLED
    }
}