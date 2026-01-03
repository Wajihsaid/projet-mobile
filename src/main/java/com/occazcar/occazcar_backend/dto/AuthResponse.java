package com.occazcar.occazcar_backend.dto;

import com.occazcar.occazcar_backend.model.User;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AuthResponse {
    private String token;
    private Long userId;
    private String email;
    private String nom;
    private String prenom;
    private User.Role role;
}