package com.recruitment.backend_app.Models;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Pattern;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "applicant_profiles")
@Data
@NoArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class ApplicantProfile {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Long id;
    
    @EqualsAndHashCode.Include // ⚡ Ajouté
    @OneToOne
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;
    
    @NotBlank
    @Column(name = "full_name", nullable = false, length = 255)
    private String fullName;
    
    @Pattern(regexp = "^\\+?[0-9]{10,15}$")
    @Column(length = 20)
    private String phone;
    
    @Past
    @Column(name = "birth_date")
    private LocalDate birthDate;
    
    @Column(length = 500)
    private String address;
    
    @Pattern(regexp = "^(https?://)?(www\\.)?linkedin\\.com/.*$") // ⚡ Validation stricte
    @Column(name = "linkedin_url", length = 255)
    private String linkedinUrl;
    
    @Column(length = 1000)
    private String bio;
    
    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;
    
    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;
    
    // Relations
    @OneToMany(mappedBy = "applicantProfile", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CV> cvs = new ArrayList<>();
    
    @OneToMany(mappedBy = "applicantProfile", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Application> applications = new ArrayList<>();
    
    // ⚡ Méthodes utilitaires pour gérer les relations bidirectionnelles
    public void addCv(CV cv) {
        cvs.add(cv);
        cv.setApplicantProfile(this);
    }
    
    public void removeCv(CV cv) {
        cvs.remove(cv);
        cv.setApplicantProfile(null);
    }
    
    public void addApplication(Application application) {
        applications.add(application);
        application.setApplicantProfile(this);
    }
    
    public void removeApplication(Application application) {
        applications.remove(application);
        application.setApplicantProfile(null);
    }
}