package com.example.serving_web_content.repository;

import com.example.serving_web_content.model.ProfilLangue;
import com.example.serving_web_content.model.Profil;
import com.example.serving_web_content.model.*;

import org.apache.ibatis.annotations.Param;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProfilLangueRepository extends JpaRepository<ProfilLangue, Long> {

    List<ProfilLangue> findByProfil(Profil profil);
//     INSERT INTO role (nom) VALUES 
// ('Candidat'),
// ('Recruteur'),
// ('Administrateur');

    @Modifying
    @Query(value = "INSERT INTO profil_langue (id_profil, id_langue, niveau) VALUES (:profilId, :langueId, :niveau)",
            nativeQuery = true)
    void saveWithIdsNative(@Param("profilId") Long profilId,
            @Param("langueId") Long langueId,
            @Param("niveau") String niveau);

@Query(value = "SELECT COUNT(*) > 0 FROM profil_langue pl " +
               "WHERE pl.id_profil = :profilId " +
               "AND pl.id_langue = :langueId " +
               "AND CASE pl.niveau " +
               "    WHEN 'Bilingue' THEN 4 " +
               "    WHEN 'Avance' THEN 3 " +
               "    WHEN 'Intermediaire' THEN 2 " +
               "    WHEN 'Debutant' THEN 1 " +
               "END >= " +
               "CASE :niveauMinimum " +
               "    WHEN 'Bilingue' THEN 4 " +
               "    WHEN 'Avance' THEN 3 " +
               "    WHEN 'Intermediaire' THEN 2 " +
               "    WHEN 'Debutant' THEN 1 " +
               "END", 
       nativeQuery = true)
int existsByProfilAndLangueAndNiveauGreaterThanEqual(
        @Param("profilId") Long profilId,
        @Param("langueId") Long langueId,
        @Param("niveauMinimum") String niveauMinimum);

    // Autres méthodes utiles
    // List<ProfilLangue> findByProfil(Profil profil);

    List<ProfilLangue> findByLangue(Langue langue);

    Optional<ProfilLangue> findByProfilAndLangue(Profil profil, Langue langue);

}
