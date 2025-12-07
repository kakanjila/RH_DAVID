package com.example.serving_web_content.repository.rh;

import com.example.serving_web_content.model.rh.Conge;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CongeRepository extends JpaRepository<Conge, Long> {
    // Ajoutez ici des méthodes personnalisées si besoin (ex: recherche par profil,
    // type, statut...)
    List<Conge> findByProfilIdAndStatut(Long profilId, String statut);

    List<Conge> findByProfilId(Long profilId);
}
