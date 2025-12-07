package com.example.serving_web_content.repository;

import com.example.serving_web_content.model.ProfilDiplome;
import com.example.serving_web_content.model.Profil;
import com.example.serving_web_content.model.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;


import java.util.Optional;

@Repository
public interface ProfilDiplomeRepository extends JpaRepository<ProfilDiplome, Long> {
     boolean existsByProfilAndDiplome(Profil profil, Diplome diplome);
    
    // Autres méthodes utiles
    List<ProfilDiplome> findByProfil(Profil profil);
    List<ProfilDiplome> findByDiplome(Diplome diplome);
    Optional<ProfilDiplome> findByProfilAndDiplome(Profil profil, Diplome diplome);
    
    // Méthode pour vérifier le niveau de diplôme
    @Query("SELECT CASE WHEN COUNT(pd) > 0 THEN true ELSE false END " +
       "FROM ProfilDiplome pd " +
       "JOIN pd.diplome d " +
       "WHERE pd.profil.id = :profilId " +
       "AND d.id = :diplomeId " +
       "AND d.ordreNiveau >= :ordreNiveauMinimum")
    boolean existsByProfilAndDiplomeWithNiveauMinimum(
        @Param("profilId") Long profilId,
        @Param("diplomeId") Long diplomeId,
        @Param("ordreNiveauMinimum") Integer ordreNiveauMinimum);
}