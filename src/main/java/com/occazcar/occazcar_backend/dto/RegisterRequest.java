package com.occazcar.occazcar_backend.dto;

import com.occazcar.occazcar_backend.model.User;
import lombok.Data;

@Data
public class RegisterRequest {
    private String email;
    private String password;
    private String nom;
    private String prenom;
    private String telephone;
    private User.Role role; // ACHETEUR ou VENDEUR
}