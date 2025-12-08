package com.recruitment.backend_app.Models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.Type;
import io.hypersistence.utils.hibernate.type.json.JsonType;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "cvs", indexes = {
    @Index(name = "idx_cv_applicant", columnList = "applicant_profile_id"),
    @Index(name = "idx_cv_primary", columnList = "is_primary") // ⚡ Ajouté pour recherches rapides
})
@Data
@NoArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class CV {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Long id;
    
    @EqualsAndHashCode.Include
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "applicant_profile_id", nullable = false)
    private ApplicantProfile applicantProfile;
    
    @NotBlank
    @Column(name = "file_name", nullable = false, length = 255)
    private String fileName;
    
    @NotBlank
    @Column(name = "file_url", nullable = false, length = 500)
    private String fileUrl; // S3 URL or local path
    
    @Column(name = "file_size")
    private Long fileSize; // in bytes
    
    // AI Analysis Result (JSON)
    @Type(JsonType.class)
    @Column(name = "parsed_data", columnDefinition = "jsonb")
    private String parsedData; // {"skills": [...], "experience": [...], "education": [...]}
    
    @Column(name = "is_primary", nullable = false) // ⚡ Ajouté nullable = false
    private Boolean isPrimary = false; // Main CV
    
    @CreationTimestamp
    @Column(name = "uploaded_at", nullable = false, updatable = false)
    private LocalDateTime uploadedAt;
    
    // Relations
    @OneToMany(mappedBy = "cv")
    @JsonIgnore // ⚡ Évite les boucles infinies lors de la sérialisation JSON
    private List<Application> applications = new ArrayList<>();
    
    // ⚡ Constructeur utile
    public CV(ApplicantProfile applicantProfile, String fileName, String fileUrl) {
        this.applicantProfile = applicantProfile;
        this.fileName = fileName;
        this.fileUrl = fileUrl;
    }
    
    // Méthodes utilitaires
    public void addApplication(Application application) {
        applications.add(application);
        application.setCv(this);
    }
    
    public void removeApplication(Application application) {
        applications.remove(application);
        application.setCv(null);
    }
}