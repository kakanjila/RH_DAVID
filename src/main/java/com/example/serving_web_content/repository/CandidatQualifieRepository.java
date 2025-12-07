package com.example.serving_web_content.repository;

import com.example.serving_web_content.model.*;

// import org.springframework.data.jpa.repository.JpaRepository;
// import org.springframework.stereotype.Repository;

// import com.example.serving_web_content.model.Annonce;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.awt.print.Pageable;

import org.springframework.data.jpa.repository.Modifying;
import jakarta.transaction.Transactional;

@Repository
public interface CandidatQualifieRepository extends JpaRepository<CandidatQualifie, Long> {
    List<CandidatQualifie> findByAnnonceId(Long annonceId);
    @Query("SELECT cq FROM CandidatQualifie cq WHERE cq.annonce.id = :annonceId ORDER BY cq.dateQualification DESC")
    List<CandidatQualifie> findLatestByAnnonceId(@Param("annonceId") Long annonceId, Pageable pageable);
    
    @Query("SELECT COUNT(cq) FROM CandidatQualifie cq WHERE cq.annonce.id = :annonceId")
    Integer countByAnnonceId(@Param("annonceId") Long annonceId);
    List<CandidatQualifie> findByProfilId(Long profilId);
    boolean existsByCandidatureId(Long candidatureId);

    // CORRECTION: Utiliser @Modifying et @Transactional pour les UPDATE
    // @Modifying
    // @Transactional
    // @Query(value = "UPDATE candidature SET statut = 'REJETE' WHERE id_profil = :idprofil", nativeQuery = true)
    // void rejeterCandidaturesByProfilId(@Param("idprofil") Long idprofil);
    
    // OU mieux: utiliser le nom standard Spring Data JPA
    @Modifying
    @Transactional
    @Query("UPDATE Candidature c SET c.statut = 'REJETE' WHERE c.profil.id = :idProfil")
    void rejeterCandidaturesByProfilId(@Param("idProfil") Long idProfil);
}