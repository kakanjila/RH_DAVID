package com.example.serving_web_content.controller;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;

import com.example.serving_web_content.model.StatutCandidature;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.HashMap;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.serving_web_content.model.Candidature;
import com.example.serving_web_content.repository.CandidatRepository;
import com.example.serving_web_content.repository.EvaluationRepository;
import com.example.serving_web_content.repository.EntretienRepository;
import com.example.serving_web_content.repository.TestQCMRepository;
import com.example.serving_web_content.repository.ContratEssaisRepository;
import com.example.serving_web_content.repository.RoleRepository;
import com.example.serving_web_content.repository.UserRepository;
import com.example.serving_web_content.repository.AnnonceRepository;
import com.example.serving_web_content.service.LangueService;
import com.example.serving_web_content.service.CandidatureService;
import com.example.serving_web_content.model.*;

import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
import java.time.LocalDateTime;

import org.springframework.web.bind.annotation.PostMapping;

import com.example.serving_web_content.model.ContratEssais;
import com.example.serving_web_content.model.Entretien;
import com.example.serving_web_content.model.Evaluation;
import com.example.serving_web_content.model.TestQCM;
import com.example.serving_web_content.model.User;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private CandidatureService candidatureService;

    @Autowired
    private CandidatRepository candidatureRepository;

    @Autowired
    private EntretienRepository entretienRepository;

    @Autowired
    private AnnonceRepository annonceRepository;

    @Autowired
    private EvaluationRepository evaluationRepository;

    @Autowired
    private TestQCMRepository testQcmRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private ContratEssaisRepository contratEssaisRepository;

    @Autowired
    private UserRepository userRepository;

    @GetMapping("/candidats-evalues")
    public String getCandidatsEvalues(Model model) {
        // Récupérer toutes les évaluations existantes
        List<Evaluation> toutesEvaluations = evaluationRepository.findAll();

        List<Map<String, Object>> candidatsAvecNotes = new ArrayList<>();

        for (Evaluation evaluation : toutesEvaluations) {
            // Récupérer l'entretien associé à cette évaluation
            Entretien entretien = evaluation.getEntretien();

            if (entretien != null) {
                // Récupérer la candidature associée à cet entretien
                Candidature candidature = entretien.getCandidature();

                if (candidature != null) {
                    Map<String, Object> candidatInfo = new HashMap<>();

                    // Informations de base
                    candidatInfo.put("candidature", candidature);
                    candidatInfo.put("profil", candidature.getProfil());
                    candidatInfo.put("annonce", candidature.getAnnonce());
                    candidatInfo.put("entretien", entretien);
                    candidatInfo.put("evaluation", evaluation);
                    candidatInfo.put("sary", candidature.getProfil().getSary());

                    // Récupérer le test QCM pour cette candidature
                    List<TestQCM> testsQcm = testQcmRepository.findByCandidatureId(candidature.getId());
                    candidatInfo.put("testQcm", testsQcm.isEmpty() ? null : testsQcm.get(0));

                    candidatsAvecNotes.add(candidatInfo);
                }
            }
        }

        model.addAttribute("candidatsAvecNotes", candidatsAvecNotes);
        return "selection_candidat";
    }

    @GetMapping("/selectionner-candidat")
    public String selectionnerCandidat(@RequestParam Long idCandidature,
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate dateDebut,
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate dateFin,
            @RequestParam(required = false) Double salaire,
            RedirectAttributes redirectAttributes) {

        Optional<Candidature> candidatureOpt = candidatureRepository.findById(idCandidature);

        if (candidatureOpt.isPresent()) {

            Candidature candidature = candidatureOpt.get();

            // Créer le contrat d'essai
            ContratEssais contrat = new ContratEssais();
            contrat.setIdCandidature(candidature.getId());
            contrat.setIdAnnonce(candidature.getAnnonce().getId());
            contrat.setIdProfil(candidature.getProfil().getId());
            contrat.setDateDebutEssai(dateDebut);
            contrat.setDateFinEssai(dateFin);
            contrat.setSalaireEssai(salaire);

            contratEssaisRepository.save(contrat);

            candidatureService.changerStatutCandidature(candidatureOpt.get().getId(), StatutCandidature.ACCEPTE,
                    "vous avez ete selectionne suivi d'un contrat d'essaie",
                    null);

            // Mettre à jour le statut de la candidature
            // candidature.setStatut(StatutCandidature.ACCEPTE );
            candidatureRepository.save(candidature);
            //    List <Role> r = roleRepository.findRole();

            annonceRepository.desactiverAnnonce(candidature.getAnnonce().getId());
            System.out.println("Annonce " + candidature.getAnnonce().getId() + " désactivée - candidat qualifié trouvé");

            // User u= new User();
            // u.setDateCreation(LocalDateTime.now());
            // u.setLogin(candidature.getProfil().getNom());
            // u.setMdp(candidature.getProfil().getPrenom());
            // u.setProfil(candidature.getProfil());
            // u.setRole(r.get(0));
            // userRepository.save(u);
            redirectAttributes.addFlashAttribute("success", "Candidat sélectionné avec succès pour un contrat d'essai");
        } else {
            redirectAttributes.addFlashAttribute("error", "Candidature non trouvée");
        }

        return "redirect:/";
    }
}
