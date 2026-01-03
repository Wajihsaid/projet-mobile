package com.occazcar.occazcar_backend.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "photos")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Photo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String url;

    @Column(name = "is_principale")
    private Boolean isPrincipale = false;

    @ManyToOne
    @JoinColumn(name = "annonce_id", nullable = false)
    @JsonIgnore
    private Annonce annonce;
}