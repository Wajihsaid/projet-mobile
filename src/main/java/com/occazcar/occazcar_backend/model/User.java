package com.occazcar.occazcar_backend.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.occazcar.occazcar_backend.model.Annonce;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    private String nom;

    @Column(nullable = false)
    private String prenom;

    private String telephone;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private Role role;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    // ✅ IMPORTANT: éviter la boucle JSON
    @JsonIgnore
    @OneToMany(mappedBy = "vendeur", cascade = CascadeType.ALL)
    private List<Annonce> annonces;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }

    public enum Role {
        ACHETEUR, VENDEUR
    }
}