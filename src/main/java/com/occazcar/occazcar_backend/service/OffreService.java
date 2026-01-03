package com.occazcar.occazcar_backend.service;

import com.occazcar.occazcar_backend.dto.OffreRequest;
import com.occazcar.occazcar_backend.model.Annonce;
import com.occazcar.occazcar_backend.model.Offre;
import com.occazcar.occazcar_backend.model.User;
import com.occazcar.occazcar_backend.repository.AnnonceRepository;
import com.occazcar.occazcar_backend.repository.OffreRepository;
import com.occazcar.occazcar_backend.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class OffreService {

    private final OffreRepository offreRepository;
    private final AnnonceRepository annonceRepository;
    private final UserRepository userRepository;

    public OffreService(OffreRepository offreRepository,
                        AnnonceRepository annonceRepository,
                        UserRepository userRepository) {
        this.offreRepository = offreRepository;
        this.annonceRepository = annonceRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public Offre createOffre(OffreRequest request, Long acheteurId) {
        User acheteur = userRepository.findById(acheteurId)
                .orElseThrow(() -> new RuntimeException("Acheteur non trouvé"));

        Annonce annonce = annonceRepository.findById(request.getAnnonceId())
                .orElseThrow(() -> new RuntimeException("Annonce non trouvée"));

        Offre offre = new Offre();
        offre.setMontant(request.getMontant());
        offre.setMessage(request.getMessage());
        offre.setAnnonce(annonce);
        offre.setAcheteur(acheteur);
        offre.setStatut("EN_ATTENTE");

        return offreRepository.save(offre);
    }

    public List<Offre> getOffresByAnnonce(Long annonceId) {
        return offreRepository.findByAnnonceId(annonceId);
    }

    public List<Offre> getOffresByAcheteur(Long acheteurId) {
        return offreRepository.findByAcheteurId(acheteurId);
    }

    @Transactional
    public Offre updateStatutOffre(Long offreId, String statut, Long vendeurId) {
        Offre offre = offreRepository.findById(offreId)
                .orElseThrow(() -> new RuntimeException("Offre non trouvée"));

        // seul le vendeur propriétaire de l'annonce peut modifier
        if (!offre.getAnnonce().getVendeur().getId().equals(vendeurId)) {
            throw new RuntimeException("Vous n'êtes pas autorisé à modifier cette offre");
        }

        offre.setStatut(statut);
        return offreRepository.save(offre);
    }

    // ✅ NOUVEAU: répondre à une offre
    @Transactional
    public Offre repondreOffre(Long offreId, String reponse, Long vendeurId) {
        Offre offre = offreRepository.findById(offreId)
                .orElseThrow(() -> new RuntimeException("Offre non trouvée"));

        // seul le vendeur propriétaire de l'annonce peut répondre
        if (!offre.getAnnonce().getVendeur().getId().equals(vendeurId)) {
            throw new RuntimeException("Vous n'êtes pas autorisé à répondre à cette offre");
        }

        offre.setReponseVendeur(reponse);
        return offreRepository.save(offre);
    }
}