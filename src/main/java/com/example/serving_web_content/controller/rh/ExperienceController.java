package com.example.serving_web_content.controller.rh;

import com.example.serving_web_content.model.Experience;
import com.example.serving_web_content.model.Profil;
import com.example.serving_web_content.model.ProfilExperience;
import com.example.serving_web_content.repository.ExperienceRepository;
import com.example.serving_web_content.repository.ProfilExperienceRepository;
import com.example.serving_web_content.repository.ProfilRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/rh/experience")
public class ExperienceController {

    @Autowired
    private ExperienceRepository experienceRepository;

    @Autowired
    private ProfilRepository profilRepository;

    @Autowired
    private ProfilExperienceRepository profilExperienceRepository;

    // 1. Liste globale des expériences (facultatif)
    @GetMapping("/liste")
    public String listeExperiences(Model model) {
        List<Experience> experiences = experienceRepository.findAll();
        model.addAttribute("experiences", experiences);
        return "rh/liste_experiences";
    }

    // 2. Afficher le formulaire d'ajout d'expérience pour un profil donné
    @GetMapping("/form")
    public String formExperience(@RequestParam Long profilId, Model model) {
        Experience experience = new Experience();
        Profil profil = profilRepository.findById(profilId)
                .orElseThrow(() -> new IllegalArgumentException("Profil non trouvé : " + profilId));

        model.addAttribute("experience", experience);
        model.addAttribute("profil", profil);
        return "rh/form_experience";
    }

    // 3. Sauvegarder l'expérience + créer la liaison dans profil_experience
    @PostMapping("/save")
    public String saveExperience(
            @ModelAttribute Experience experience,
            @RequestParam Long profilId) {

        // Étape 1 : Sauvegarder l'expérience
        Experience savedExperience = experienceRepository.save(experience);

        // Étape 2 : Récupérer le profil
        Profil profil = profilRepository.findById(profilId)
                .orElseThrow(() -> new IllegalArgumentException("Profil non trouvé : " + profilId));

        // Étape 3 : Créer la liaison dans la table profil_experience
        ProfilExperience lien = new ProfilExperience();
        lien.setProfil(profil);
        lien.setExperience(savedExperience);
        profilExperienceRepository.save(lien);

        // Redirection vers la fiche du profil ou liste
        return "redirect:/rh/profil/" + profilId; // ou /rh/experience/liste si vous préférez
    }

    // Bonus : Supprimer une expérience d'un profil
    @PostMapping("/delete")
    public String deleteExperience(@RequestParam Long profilId, @RequestParam Long experienceId) {
        // Supprimer la liaison
        profilExperienceRepository.deleteByProfilIdAndExperienceId(profilId, experienceId);
        
        // Optionnel : supprimer l'expérience si plus utilisée ailleurs
        // (ou garder pour historique)
        
        return "redirect:/rh/profil/" + profilId;
    }
}