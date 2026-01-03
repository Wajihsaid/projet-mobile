package com.occazcar.occazcar_backend.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.occazcar.occazcar_backend.model.Offre;
import com.occazcar.occazcar_backend.model.Photo;
import com.occazcar.occazcar_backend.model.User;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "annonces")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Annonce {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String marque;

    @Column(nullable = false)
    private String modele;

    @Column(nullable = false)
    private Integer annee;

    @Column(nullable = false)
    private Integer kilometrage;

    @Column(nullable = false)
    private Double prix;

    private String carburant;
    private String transmission;
    private String couleur;

    @Column(length = 2000)
    private String description;

    private String ville;
    private String codePostal;
    private Integer nombrePortes;
    private Integer nombrePlaces;
    private String etat;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @ManyToOne
    @JoinColumn(name = "vendeur_id", nullable = false)
    private User vendeur;

    @OneToMany(mappedBy = "annonce", cascade = CascadeType.ALL)
    private List<Photo> photos;

    // ✅ IMPORTANT: éviter boucle JSON (offre -> annonce -> offres ...)
    @JsonIgnore
    @OneToMany(mappedBy = "annonce", cascade = CascadeType.ALL)
    private List<Offre> offres;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}