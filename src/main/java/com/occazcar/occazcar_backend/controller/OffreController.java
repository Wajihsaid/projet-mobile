package com.occazcar.occazcar_backend.controller;

import com.occazcar.occazcar_backend.dto.OffreRequest;
import com.occazcar.occazcar_backend.dto.ReponseOffreRequest;
import com.occazcar.occazcar_backend.model.Offre;
import com.occazcar.occazcar_backend.service.OffreService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/offres")
@CrossOrigin(origins = "*")
public class OffreController {

    private final OffreService offreService;

    public OffreController(OffreService offreService) {
        this.offreService = offreService;
    }

    @PostMapping
    public ResponseEntity<Offre> createOffre(
            @RequestBody OffreRequest request,
            @RequestHeader("User-Id") Long acheteurId) {
        try {
            Offre offre = offreService.createOffre(request, acheteurId);
            return ResponseEntity.ok(offre);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/annonce/{annonceId}")
    public ResponseEntity<List<Offre>> getOffresByAnnonce(@PathVariable Long annonceId) {
        return ResponseEntity.ok(offreService.getOffresByAnnonce(annonceId));
    }

    @GetMapping("/acheteur/{acheteurId}")
    public ResponseEntity<List<Offre>> getOffresByAcheteur(@PathVariable Long acheteurId) {
        return ResponseEntity.ok(offreService.getOffresByAcheteur(acheteurId));
    }

    @PutMapping("/{offreId}/statut")
    public ResponseEntity<Offre> updateStatutOffre(
            @PathVariable Long offreId,
            @RequestBody Map<String, String> body,
            @RequestHeader("User-Id") Long vendeurId) {
        try {
            String statut = body.get("statut");
            Offre offre = offreService.updateStatutOffre(offreId, statut, vendeurId);
            return ResponseEntity.ok(offre);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    // ✅ NOUVEAU: réponse du vendeur
    @PutMapping("/{offreId}/reponse")
    public ResponseEntity<Offre> repondreOffre(
            @PathVariable Long offreId,
            @RequestBody ReponseOffreRequest body,
            @RequestHeader("User-Id") Long vendeurId) {
        try {
            Offre updated = offreService.repondreOffre(offreId, body.getReponse(), vendeurId);
            return ResponseEntity.ok(updated);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
}