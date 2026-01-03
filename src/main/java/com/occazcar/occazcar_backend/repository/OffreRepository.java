package com.occazcar.occazcar_backend.repository;

import com.occazcar.occazcar_backend.model.Offre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface OffreRepository extends JpaRepository<Offre, Long> {
    List<Offre> findByAnnonceId(Long annonceId);
    List<Offre> findByAcheteurId(Long acheteurId);
}