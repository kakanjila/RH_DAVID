package com.example.serving_web_content.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.serving_web_content.model.Annonce;

import jakarta.transaction.Transactional;

@Repository
public interface AnnonceRepository extends JpaRepository<Annonce, Long> {

    /**
     * Trouve toutes les annonces actives (recrute = true) triées par date de
     * publication décroissante Cette méthode utilise la convention de nommage
     * Spring Data JPA
     */
    List<Annonce> findAllByRecruteTrueOrderByDatePublicationDesc();

    List<Annonce> findAll();

    /**
     * Trouve les annonces par branche et active
     */
    List<Annonce> findByBrancheIdAndRecruteTrueOrderByDatePublicationDesc(Long brancheId);

    /**
     * Trouve les annonces par localisation et active
     */
    List<Annonce> findByLocalisationContainingIgnoreCaseAndRecruteTrueOrderByDatePublicationDesc(String localisation);

    @Query(value = "Select * from annonce where recrute=true", nativeQuery = true)
    List<Annonce> getActive();

    /**
     * Recherche avancée avec tous les filtres
     */
    @Query("SELECT a FROM Annonce a WHERE "
            + "(:keyword IS NULL OR LOWER(a.titre) LIKE LOWER(CONCAT('%', :keyword, '%')) OR "
            + "LOWER(a.description) LIKE LOWER(CONCAT('%', :keyword, '%'))) AND "
            + "(:brancheId IS NULL OR a.branche.id = :brancheId) AND "
            + "(:localisation IS NULL OR LOWER(a.localisation) LIKE LOWER(CONCAT('%', :localisation, '%'))) AND "
            + "a.recrute = true AND a.dateFin > :now "
            + "ORDER BY a.datePublication DESC")
    List<Annonce> findByFilters(
            @Param("keyword") String keyword,
            @Param("brancheId") Long brancheId,
            @Param("localisation") String localisation,
            @Param("now") LocalDateTime now);

    /**
     * Méthode par défaut pour utiliser la date actuelle
     */
    default List<Annonce> findByFilters(String keyword, Long brancheId, String localisation) {
        return findByFilters(keyword, brancheId, localisation, LocalDateTime.now());
    }

    /**
     * Compte le nombre d'annonces actives
     */
    long countByRecruteTrueAndDateFinAfter(LocalDateTime now);

    /**
     * Trouve les annonces actives avec un diplôme spécifique requis
     */
    List<Annonce> findByDiplomeRequisIdAndRecruteTrueOrderByDatePublicationDesc(Long diplomeId);

    /**
     * Trouve les annonces actives avec un niveau de langue spécifique
     */
    List<Annonce> findByLangueRequiseIdAndNiveauLangueMinimumAndRecruteTrueOrderByDatePublicationDesc(
            Long langueId, String niveauLangueMinimum);

    List<Annonce> findByRecruteTrue();

    @Query(value = "SELECT a.* FROM annonce a "
            + "LEFT JOIN diplome d ON a.id_diplome_requis = d.id "
            + "LEFT JOIN langue l ON a.id_langue_requise = l.id "
            + "LEFT JOIN branche b ON a.id_branche = b.id "
            + "WHERE (:langueId IS NULL OR a.id_langue_requise = :langueId) "
            + "AND (:diplomeId IS NULL OR a.id_diplome_requis = :diplomeId) "
            + "AND (:localisation IS NULL OR a.localisation LIKE CONCAT('%', :localisation, '%')) "
            + "AND (:experience IS NULL OR "
            + "(:experience = 0 AND a.annees_experience_requises BETWEEN 0 AND 2) OR "
            + "(:experience = 3 AND a.annees_experience_requises BETWEEN 3 AND 5) OR "
            + "(:experience = 6 AND a.annees_experience_requises BETWEEN 6 AND 10) OR "
            + "(:experience = 11 AND a.annees_experience_requises >= 11)) "
            + "AND (:brancheId IS NULL OR a.id_branche = :brancheId) "
            + "AND (:recrute IS NULL OR a.recrute = :recrute) "
            + "ORDER BY a.date_publication DESC",
            nativeQuery = true)
    List<Annonce> findByFiltress(
            @Param("langueId") Integer langueId,
            @Param("diplomeId") Integer diplomeId,
            @Param("localisation") String localisation,
            @Param("brancheId") Integer brancheId,
            @Param("recrute") Boolean recrute,
            @Param("experience") Integer experience
    );

    // Méthode 1: Mettre à jour une annonce spécifique
    @Modifying
    @Transactional
    @Query("UPDATE Annonce a SET a.recrute = false WHERE a.id = :idAnnonce")
    void desactiverAnnonce(@Param("idAnnonce") Long idAnnonce);

    // Méthode 2: Mettre à jour par profil (si besoin)
    @Modifying
    @Transactional
    @Query("UPDATE Annonce a SET a.recrute = false WHERE a.id IN "
            + "(SELECT c.annonce.id FROM Candidature c WHERE c.profil.id = :idProfil)")
    void desactiverAnnoncesByProfilCandidat(@Param("idProfil") Long idProfil);

    // Méthode 3: Mettre à jour basé sur la date de fin
    @Modifying
    @Transactional
    @Query("UPDATE Annonce a SET a.recrute = false WHERE a.dateFin < :now")
    void desactiverAnnoncesExpirees(@Param("now") LocalDateTime now);

}
