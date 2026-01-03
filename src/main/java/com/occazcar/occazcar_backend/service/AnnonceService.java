package com.occazcar.occazcar_backend.service;


import com.occazcar.occazcar_backend.dto.AnnonceRequest;
import com.occazcar.occazcar_backend.model.Annonce;
import com.occazcar.occazcar_backend.model.Photo;
import com.occazcar.occazcar_backend.model.User;
import com.occazcar.occazcar_backend.repository.AnnonceRepository;
import com.occazcar.occazcar_backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AnnonceService {

    private final AnnonceRepository annonceRepository;
    private final UserRepository userRepository;

    @Transactional
    public Annonce createAnnonce(AnnonceRequest request, Long vendeurId) {
        User vendeur = userRepository.findById(vendeurId)
                .orElseThrow(() -> new RuntimeException("Vendeur non trouvé"));

        if (vendeur.getRole() != User.Role.VENDEUR) {
            throw new RuntimeException("Seuls les vendeurs peuvent créer des annonces");
        }

        Annonce annonce = new Annonce();
        annonce.setMarque(request.getMarque());
        annonce.setModele(request.getModele());
        annonce.setAnnee(request.getAnnee());
        annonce.setKilometrage(request.getKilometrage());
        annonce.setPrix(request.getPrix());
        annonce.setCarburant(request.getCarburant());
        annonce.setTransmission(request.getTransmission());
        annonce.setCouleur(request.getCouleur());
        annonce.setDescription(request.getDescription());
        annonce.setVille(request.getVille());
        annonce.setCodePostal(request.getCodePostal());
        annonce.setNombrePortes(request.getNombrePortes());
        annonce.setNombrePlaces(request.getNombrePlaces());
        annonce.setEtat(request.getEtat());
        annonce.setVendeur(vendeur);

        // Ajouter les photos
        if (request.getPhotosUrls() != null && !request.getPhotosUrls().isEmpty()) {
            List<Photo> photos = request.getPhotosUrls().stream()
                    .map(url -> {
                        Photo photo = new Photo();
                        photo.setUrl(url);
                        photo.setAnnonce(annonce);
                        photo.setIsPrincipale(request.getPhotosUrls().indexOf(url) == 0);
                        return photo;
                    })
                    .collect(Collectors.toList());
            annonce.setPhotos(photos);
        }

        return annonceRepository.save(annonce);
    }

    public List<Annonce> getAllAnnonces() {
        return annonceRepository.findAll();
    }

    public List<Annonce> getAnnoncesByVendeur(Long vendeurId) {
        return annonceRepository.findByVendeurId(vendeurId);
    }

    public Annonce getAnnonceById(Long id) {
        return annonceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Annonce non trouvée"));
    }

    @Transactional
    public Annonce updateAnnonce(Long id, AnnonceRequest request, Long vendeurId) {
        Annonce annonce = annonceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Annonce non trouvée"));

        if (!annonce.getVendeur().getId().equals(vendeurId)) {
            throw new RuntimeException("Vous n'êtes pas autorisé à modifier cette annonce");
        }

        annonce.setMarque(request.getMarque());
        annonce.setModele(request.getModele());
        annonce.setAnnee(request.getAnnee());
        annonce.setKilometrage(request.getKilometrage());
        annonce.setPrix(request.getPrix());
        annonce.setCarburant(request.getCarburant());
        annonce.setTransmission(request.getTransmission());
        annonce.setCouleur(request.getCouleur());
        annonce.setDescription(request.getDescription());
        annonce.setVille(request.getVille());
        annonce.setCodePostal(request.getCodePostal());
        annonce.setNombrePortes(request.getNombrePortes());
        annonce.setNombrePlaces(request.getNombrePlaces());
        annonce.setEtat(request.getEtat());

        return annonceRepository.save(annonce);
    }

    @Transactional
    public void deleteAnnonce(Long id, Long vendeurId) {
        Annonce annonce = annonceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Annonce non trouvée"));

        if (!annonce.getVendeur().getId().equals(vendeurId)) {
            throw new RuntimeException("Vous n'êtes pas autorisé à supprimer cette annonce");
        }

        annonceRepository.delete(annonce);
    }

    public List<Annonce> searchAnnonces(String marque, String modele,
                                        Double prixMin, Double prixMax,
                                        Integer anneeMin, Integer anneeMax,
                                        String carburant) {
        return annonceRepository.searchAnnonces(marque, modele, prixMin, prixMax,
                anneeMin, anneeMax, carburant);
    }
}