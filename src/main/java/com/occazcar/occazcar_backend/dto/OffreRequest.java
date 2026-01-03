package com.occazcar.occazcar_backend.dto;

import lombok.Data;

@Data
public class OffreRequest {
    private Long annonceId;
    private Double montant;
    private String message;
}