package com.occazcar.occazcar_backend.controller;

import com.occazcar.occazcar_backend.dto.AnnonceRequest;
import com.occazcar.occazcar_backend.model.Annonce;
import com.occazcar.occazcar_backend.service.AnnonceService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/annonces")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class AnnonceController {

    private final AnnonceService annonceService;

    @PostMapping
    public ResponseEntity<Annonce> createAnnonce(
            @RequestBody AnnonceRequest request,
            @RequestHeader("User-Id") Long vendeurId) {
        try {
            Annonce annonce = annonceService.createAnnonce(request, vendeurId);
            return ResponseEntity.ok(annonce);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping
    public ResponseEntity<List<Annonce>> getAllAnnonces() {
        return ResponseEntity.ok(annonceService.getAllAnnonces());
    }

    @GetMapping("/vendeur/{vendeurId}")
    public ResponseEntity<List<Annonce>> getAnnoncesByVendeur(@PathVariable Long vendeurId) {
        return ResponseEntity.ok(annonceService.getAnnoncesByVendeur(vendeurId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Annonce> getAnnonceById(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(annonceService.getAnnonceById(id));
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Annonce> updateAnnonce(
            @PathVariable Long id,
            @RequestBody AnnonceRequest request,
            @RequestHeader("User-Id") Long vendeurId) {
        try {
            Annonce annonce = annonceService.updateAnnonce(id, request, vendeurId);
            return ResponseEntity.ok(annonce);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAnnonce(
            @PathVariable Long id,
            @RequestHeader("User-Id") Long vendeurId) {
        try {
            annonceService.deleteAnnonce(id, vendeurId);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/search")
    public ResponseEntity<List<Annonce>> searchAnnonces(
            @RequestParam(required = false) String marque,
            @RequestParam(required = false) String modele,
            @RequestParam(required = false) Double prixMin,
            @RequestParam(required = false) Double prixMax,
            @RequestParam(required = false) Integer anneeMin,
            @RequestParam(required = false) Integer anneeMax,
            @RequestParam(required = false) String carburant) {

        List<Annonce> annonces = annonceService.searchAnnonces(
                marque, modele, prixMin, prixMax, anneeMin, anneeMax, carburant);
        return ResponseEntity.ok(annonces);
    }
}