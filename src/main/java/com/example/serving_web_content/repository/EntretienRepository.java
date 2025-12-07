package com.example.serving_web_content.repository;

import com.example.serving_web_content.model.Annonce;

// import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
// import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;

import com.example.serving_web_content.model.*;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.List;

@Repository
public interface EntretienRepository extends JpaRepository<Entretien, Long> {
    List<Entretien> findByStatut(StatutEntretien statut);
    List<Entretien> findByDatetimeDebutBetween(LocalDateTime start, LocalDateTime end);


     // Trouver tous les entretiens pour une annonce, triés par date de début
    @Query("SELECT e FROM Entretien e WHERE e.candidature.annonce = :annonce ORDER BY e.datetimeDebut")
    List<Entretien> findByCandidatureAnnonceOrderByDatetimeDebut(@Param("annonce") Annonce annonce);
    
    // Trouver les entretiens pour une candidature
    List<Entretien> findByCandidature(Candidature candidature);


    List<Entretien> findAllByOrderByDatetimeDebut();
    
    @Query("SELECT e FROM Entretien e WHERE e.candidature.annonce.recrute = true ORDER BY e.datetimeDebut")
    List<Entretien> findEntretiensActifs();

    
    @Query("SELECT e FROM Entretien e WHERE e.candidature.id = :candidatureId")
    Optional<Entretien> findFirstByCandidatureId(@Param("candidatureId") Long candidatureId);

    @Query(value = "SELECT * FROM entretien WHERE id_candidature = :candidatureId", nativeQuery = true)
    List<Entretien> findByCandidatureId(@Param("candidatureId") Long candidatureId);


}