package com.occazcar.occazcar_backend.dto;

import lombok.Data;
import java.util.List;

@Data
public class AnnonceRequest {
    private String marque;
    private String modele;
    private Integer annee;
    private Integer kilometrage;
    private Double prix;
    private String carburant;
    private String transmission;
    private String couleur;
    private String description;
    private String ville;
    private String codePostal;
    private Integer nombrePortes;
    private Integer nombrePlaces;
    private String etat;
    private List<String> photosUrls;
}