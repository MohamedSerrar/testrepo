package com.recruitment.backend_app.Models;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "recruiter_profiles")
@Data
@NoArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class RecruiterProfile {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Long id;
    
    @EqualsAndHashCode.Include
    @OneToOne
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;
    
    @NotBlank
    @Column(name = "company_name", nullable = false, length = 255)
    private String companyName;
    
    @Column(length = 100)
    private String position; // HR Manager, Recruiter, etc.
    
    @Pattern(regexp = "^\\+?[0-9]{10,15}$")
    @Column(length = 20)
    private String phone;
    
    @Column(length = 500)
    private String bio;
    
    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;
    
    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;
    
    // Relations
    @OneToMany(mappedBy = "recruiterProfile", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Job> jobs = new ArrayList<>();
    
    // Méthodes utilitaires
    public void addJob(Job job) {
        jobs.add(job);
        job.setRecruiterProfile(this);
    }
    
    public void removeJob(Job job) {
        jobs.remove(job);
        job.setRecruiterProfile(null);
    }
}
