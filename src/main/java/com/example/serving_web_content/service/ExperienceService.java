package com.example.serving_web_content.service;

import com.example.serving_web_content.model.Experience;
import com.example.serving_web_content.repository.ExperienceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class ExperienceService {

    @Autowired
    private ExperienceRepository experienceRepository;

    // Récupérer toutes les expériences
    public List<Experience> getAllExperiences() {
        return experienceRepository.findAll();
    }

    // Récupérer une expérience par ID
    public Optional<Experience> getExperienceById(Long id) {
        return experienceRepository.findById(id);
    }

    // Créer ou mettre à jour une expérience
    public Experience saveExperience(Experience experience) {
        return experienceRepository.save(experience);
    }

    // Supprimer une expérience
    public void deleteExperience(Long id) {
        experienceRepository.deleteById(id);
    }

    // Rechercher des expériences par poste
    public List<Experience> getExperiencesByPoste(String poste) {
        return experienceRepository.findByPosteContainingIgnoreCase(poste);
    }

    // Rechercher des expériences par entreprise
    public List<Experience> getExperiencesByEntreprise(String entreprise) {
        return experienceRepository.findByEntrepriseContainingIgnoreCase(entreprise);
    }

    // Rechercher des expériences en cours
    public List<Experience> getCurrentExperiences() {
        return experienceRepository.findByDateFinIsNull();
    }

    // Rechercher des expériences entre deux dates
    public List<Experience> getExperiencesBetweenDates(LocalDate start, LocalDate end) {
        return experienceRepository.findByDateDebutBetween(start, end);
    }
}