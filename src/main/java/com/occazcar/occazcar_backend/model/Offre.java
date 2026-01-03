package com.occazcar.occazcar_backend.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "offres")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Offre {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Double montant;

    @Column(length = 1000)
    private String message;

    @Column(length = 1000)
    private String reponseVendeur;

    @Column(nullable = false)
    private String statut; // EN_ATTENTE, ACCEPTEE, REFUSEE

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @ManyToOne
    @JoinColumn(name = "annonce_id", nullable = false)
    @JsonIgnore
    private Annonce annonce;

    @ManyToOne
    @JoinColumn(name = "acheteur_id", nullable = false)
    private User acheteur;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        if (statut == null) statut = "EN_ATTENTE";
    }
}