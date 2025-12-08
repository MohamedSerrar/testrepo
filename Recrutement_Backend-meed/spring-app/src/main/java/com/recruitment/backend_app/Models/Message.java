package com.recruitment.backend_app.Models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "messages", indexes = {
    @Index(name = "idx_msg_application", columnList = "application_id"),
    @Index(name = "idx_msg_sender", columnList = "sender_id"),
    @Index(name = "idx_msg_receiver", columnList = "receiver_id"),
    @Index(name = "idx_msg_created", columnList = "created_at"),
    @Index(name = "idx_msg_read", columnList = "is_read") // ⚡ Ajouté pour filtrer messages non lus
})
@Data
@NoArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Message {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "application_id", nullable = false)
    @JsonIgnore // ⚡ Évite les boucles infinies
    private Application application;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sender_id", nullable = false)
    private User sender;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "receiver_id", nullable = false)
    private User receiver;
    
    @NotBlank
    @Column(nullable = false, columnDefinition = "TEXT")
    private String content;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private MessageType type = MessageType.TEXT; // ⚡ Future-proof pour fichiers/système
    
    @Column(name = "is_read", nullable = false)
    private Boolean isRead = false;
    
    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;
    
    // ⚡ Constructeur utile
    public Message(Application application, User sender, User receiver, String content) {
        this.application = application;
        this.sender = sender;
        this.receiver = receiver;
        this.content = content;
    }
    
    // ⚡ Garantit la valeur par défaut
    @PrePersist
    public void prePersist() {
        if (isRead == null) isRead = false;
        if (type == null) type = MessageType.TEXT;
    }
    
    // ⚡ Enum pour types de messages (extensible)
    public enum MessageType {
        TEXT,           // Message texte classique
        FILE,           // Fichier attaché (CV supplémentaire, documents...)
        SYSTEM          // Message automatique ("Entretien planifié le...")
    }
}