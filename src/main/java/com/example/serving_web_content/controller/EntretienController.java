package com.example.serving_web_content.controller;

import com.example.serving_web_content.model.*;
import com.example.serving_web_content.repository.*;

import org.springframework.stereotype.Controller;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.serving_web_content.repository.DiplomeRepository;
import com.example.serving_web_content.service.CandidatureService;

import com.example.serving_web_content.repository.EntretienRepository;
import com.example.serving_web_content.repository.CandidatRepository;
import com.example.serving_web_content.repository.*;
import com.example.serving_web_content.model.*;

import org.springframework.ui.Model;

import com.example.serving_web_content.repository.ProfilRepository;

@Controller
@RequestMapping("/entretien")
public class EntretienController {
    
    
    @Autowired
    private EntretienRepository entretienRepository;
    
    @Autowired
    private CandidatureService candidatureService;
    
    @Autowired
    private CandidatRepository candidatureRepository;
    
    @Autowired
    private EvaluationRepository evaluationRepository;
    
    // Page 1: Liste des candidats à interviewer
    @GetMapping("/liste")
public String listeEntretiens(Model model) {
    try {
        System.out.println("DEBUG - Chargement des entretiens...");
        
        // Test: vérifier tous les statuts existants
        List<Candidature> toutesCandidatures = candidatureRepository.findAll();
        Set<String> statutsUniques = toutesCandidatures.stream()
            .map(Candidature::getStatut)
            .map(Object::toString)
            .collect(Collectors.toSet());
        
        System.out.println("DEBUG - Statuts trouvés en base: " + statutsUniques);
        
        List<Entretien> entretiens = entretienRepository.findAllByOrderByDatetimeDebut();
        System.out.println("DEBUG - Nombre d'entretiens trouvés: " + entretiens.size());
        
        model.addAttribute("entretiens", entretiens);
        return "liste_entretiens";
        
    } catch (Exception e) {
        System.out.println("DEBUG - Erreur détaillée: " + e.getMessage());
        e.printStackTrace();
        model.addAttribute("error", "Erreur technique: " + e.getMessage());
        return "liste_entretiens";
    }
}
    
    // Page 2: Formulaire d'évaluation d'entretien
    @GetMapping("/evaluation/{idEntretien}")
    public String formulaireEvaluation(@PathVariable Long idEntretien, Model model) {
        Optional<Entretien> entretienOpt = entretienRepository.findById(idEntretien);
        if (entretienOpt.isPresent()) {
            model.addAttribute("entretien", entretienOpt.get());
            return "evaluation_entretien";
        }
        return "redirect:/entretien/liste";
    }
    
    // Soumission de l'évaluation
    @PostMapping("/evaluation/{idEntretien}")
    public String soumettreEvaluation(@PathVariable Long idEntretien,
                                    @RequestParam Integer softSkills,
                                    @RequestParam Integer aptitude,
                                    @RequestParam Integer physique,
                                    @RequestParam Integer vision,
                                    @RequestParam Integer capaciteDebrouille,
                                    RedirectAttributes redirectAttributes) {
        
        try {
            Optional<Entretien> entretienOpt = entretienRepository.findById(idEntretien);
            if (entretienOpt.isPresent()) {
                Entretien entretien = entretienOpt.get();
                
                // Calcul du score total
                int noteTotale = softSkills + aptitude + physique + vision + capaciteDebrouille;
                
                // Création de l'évaluation
                Evaluation evaluation = new Evaluation();
                evaluation.setEntretien(entretien);
                evaluation.setNote(noteTotale);
                evaluation.setDateEvaluation(LocalDateTime.now());
                
                evaluationRepository.save(evaluation);
                
                // Mettre à jour le statut de l'entretien
                StatutEntretien statut = determinerStatut(noteTotale);
                entretien.setStatut(statut);
                entretienRepository.save(entretien);
                
                // Mettre à jour le statut de la candidature
                Candidature candidature = entretien.getCandidature();
                if (noteTotale >= 15) { // Seuil de réussite

                candidatureService.changerStatutCandidature(candidature.getId(), StatutCandidature.ACCEPTE,
                "vous etes eligible pour le poste",
                null);
                    // candidature.setStatut(StatutCandidature.ACCEPTE);
                    
                } else {
                    candidatureService.changerStatutCandidature(candidature.getId(), StatutCandidature.REJETE,
                "vous n'etes pas apte pour le poste",
                null);
                    // candidature.setStatut( StatutCandidature.REJETE );
                }
                candidatureRepository.save(candidature);
                
                redirectAttributes.addFlashAttribute("success", "Évaluation enregistrée avec succès! Score: " + noteTotale + "/25");
            }
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Erreur lors de l'enregistrement de l'évaluation");
        }
        
        return "redirect:/entretien/liste";
    }
    
    private StatutEntretien determinerStatut(int note) {
        if (note >= 20) return StatutEntretien.ELEVE ;
        if (note >= 15) return StatutEntretien.MOYEN ;
        return StatutEntretien.FAIBLE;
    }
}