package com.example.serving_web_content.repository;

import com.example.serving_web_content.model.Candidature;


import java.util.Optional;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface CandidatRepository extends JpaRepository<Candidature, Long> {
    List<Candidature> findAll();

    Optional<Candidature> findById(Long id);

     List<Candidature> findByStatut(String statut);

      // REQUÊTE NATIVE - fonctionnera à coup sûr
    @Query(value = "SELECT * FROM candidature WHERE statut = :statut", nativeQuery = true)
    List<Candidature> findByStatutNative(@Param("statut") String statut);
    
    // Alternative: chercher spécifiquement les candidatures avec entretien
    @Query(value = "SELECT * FROM candidature WHERE statut = 'entretien'", nativeQuery = true)
    List<Candidature> findCandidaturesAvecEntretien();
}