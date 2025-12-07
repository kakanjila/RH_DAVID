// ProfilExperienceRepository.java
package com.example.serving_web_content.repository;

import com.example.serving_web_content.model.Experience;
import com.example.serving_web_content.model.Profil;
import com.example.serving_web_content.model.ProfilExperience;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

public interface ProfilExperienceRepository extends JpaRepository<ProfilExperience, Long> {

    @Modifying
    @Query("DELETE FROM ProfilExperience pe WHERE pe.profil.id = :profilId AND pe.experience.id = :experienceId")
    void deleteByProfilIdAndExperienceId(Long profilId, Long experienceId);

    // Pour récupérer les expériences d'un profil
    @Query("SELECT pe.experience FROM ProfilExperience pe WHERE pe.profil.id = :profilId")
    List<Experience> findExperiencesByProfilId(Long profilId);
    List<ProfilExperience> findByProfil(Profil profil);
    
}