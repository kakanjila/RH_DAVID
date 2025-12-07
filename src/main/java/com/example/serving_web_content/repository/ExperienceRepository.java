package com.example.serving_web_content.repository;

import com.example.serving_web_content.model.Experience;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ExperienceRepository extends JpaRepository<Experience, Long> {

    // Trouver toutes les expériences par poste
    List<Experience> findByPoste(String poste);
    
    // Trouver toutes les expériences par entreprise
    List<Experience> findByEntreprise(String entreprise);
    
    // Trouver toutes les expériences par poste contenant une chaîne de caractères (recherche insensible à la casse)
    List<Experience> findByPosteContainingIgnoreCase(String poste);
    
    // Trouver toutes les expériences par entreprise contenant une chaîne de caractères (recherche insensible à la casse)
    List<Experience> findByEntrepriseContainingIgnoreCase(String entreprise);
    
    // Trouver les expériences avec date de début après une certaine date
    List<Experience> findByDateDebutAfter(LocalDate date);
    
    // Trouver les expériences avec date de début avant une certaine date
    List<Experience> findByDateDebutBefore(LocalDate date);
    
    // Trouver les expériences entre deux dates de début
    List<Experience> findByDateDebutBetween(LocalDate startDate, LocalDate endDate);
    
    // Recherche personnalisée avec JPQL : trouver les expériences par poste et entreprise
    @Query("SELECT e FROM Experience e WHERE LOWER(e.poste) LIKE LOWER(CONCAT('%', :poste, '%')) AND LOWER(e.entreprise) LIKE LOWER(CONCAT('%', :entreprise, '%'))")
    List<Experience> findByPosteAndEntreprise(@Param("poste") String poste, @Param("entreprise") String entreprise);
    
    // Recherche des expériences en cours (sans date de fin)
    List<Experience> findByDateFinIsNull();
    
    // Recherche des expériences terminées (avec date de fin)
    List<Experience> findByDateFinIsNotNull();
    
    // Recherche des expériences terminées après une certaine date
    List<Experience> findByDateFinAfter(LocalDate date);

    @Query("SELECT ROUND(SUM(TIMESTAMPDIFF(MONTH, e.dateDebut, COALESCE(e.dateFin, CURRENT_DATE))) / 12.0, 1) " +
        "FROM ProfilExperience pe " +
        "JOIN pe.experience e " +
        "WHERE pe.profil.id = :profilId")
    Double calculerAnneesExperience(@Param("profilId") Long profilId);

}