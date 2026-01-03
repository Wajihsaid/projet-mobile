package com.occazcar.occazcar_backend.repository;


import com.occazcar.occazcar_backend.model.Annonce;
import com.occazcar.occazcar_backend.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface AnnonceRepository extends JpaRepository<Annonce, Long> {

    List<Annonce> findByVendeur(User vendeur);

    List<Annonce> findByVendeurId(Long vendeurId);

    @Query("SELECT a FROM Annonce a WHERE " +
            "(:marque IS NULL OR LOWER(a.marque) LIKE LOWER(CONCAT('%', :marque, '%'))) AND " +
            "(:modele IS NULL OR LOWER(a.modele) LIKE LOWER(CONCAT('%', :modele, '%'))) AND " +
            "(:prixMin IS NULL OR a.prix >= :prixMin) AND " +
            "(:prixMax IS NULL OR a.prix <= :prixMax) AND " +
            "(:anneeMin IS NULL OR a.annee >= :anneeMin) AND " +
            "(:anneeMax IS NULL OR a.annee <= :anneeMax) AND " +
            "(:carburant IS NULL OR a.carburant = :carburant)")
    List<Annonce> searchAnnonces(
            @Param("marque") String marque,
            @Param("modele") String modele,
            @Param("prixMin") Double prixMin,
            @Param("prixMax") Double prixMax,
            @Param("anneeMin") Integer anneeMin,
            @Param("anneeMax") Integer anneeMax,
            @Param("carburant") String carburant
    );
}