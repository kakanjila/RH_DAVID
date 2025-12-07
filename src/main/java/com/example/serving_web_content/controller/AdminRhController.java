package com.example.serving_web_content.controller;

import com.example.serving_web_content.model.Profil;
import com.example.serving_web_content.model.rh.Conge;
import com.example.serving_web_content.model.rh.Contrat;
import com.example.serving_web_content.model.rh.DocumentRH;
import com.example.serving_web_content.model.rh.Presence;
import com.example.serving_web_content.repository.ProfilRepository;
import com.example.serving_web_content.repository.rh.CongeRepository;
import com.example.serving_web_content.repository.rh.ContratRepository;
import com.example.serving_web_content.repository.rh.DocumentRHRepository;
import com.example.serving_web_content.repository.rh.PresenceRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Controller
public class AdminRhController {
    @Autowired
    private ProfilRepository profilRepository;

    @Autowired
    private CongeRepository congeRepository;

    @Autowired
    private ContratRepository contratRepository;

    @Autowired
    private DocumentRHRepository documentRHRepository;

    @Autowired
    private PresenceRepository presenceRepository;

    @GetMapping("/admin/liste-profils")
    public String listeProfils(Model model) {
        List<Profil> profils = profilRepository.findAll();
        model.addAttribute("profils", profils);
        return "liste_profils";
    }

    @GetMapping("/admin/liste-contrats")
    public String listeContrats(Model model) {
        List<Contrat> contrats = contratRepository.findAll();
        model.addAttribute("contrats", contrats);
        return "liste_contrats";
    }

    @GetMapping("/admin/liste-documents")
    public String listeDocuments(Model model) {
        List<DocumentRH> documents = documentRHRepository.findAll();
        model.addAttribute("documents", documents);
        return "liste_documents";
    }

    @GetMapping("/admin/liste-conges")
    public String listeConges(Model model) {
        List<Conge> conges = congeRepository.findAll();
        model.addAttribute("conges", conges);
        return "liste_conges";
    }

    @GetMapping("/admin/liste-absences")
    public String listeAbsences(Model model) {
        List<Presence> absences = presenceRepository.findAll();
        model.addAttribute("absences", absences);
        return "liste_absences";
    }

    @GetMapping("/admin/solde-conges/{profilId}")
    public String soldeConges(@PathVariable Long profilId, Model model) {
        List<Conge> conges = congeRepository.findByProfilId(profilId);
        long payes = conges.stream().filter(c -> "payé".equalsIgnoreCase(c.getType())).count();
        long maladie = conges.stream().filter(c -> "maladie".equalsIgnoreCase(c.getType())).count();
        long exceptionnels = conges.stream().filter(c -> "exceptionnel".equalsIgnoreCase(c.getType())).count();
        model.addAttribute("payes", payes);
        model.addAttribute("maladie", maladie);
        model.addAttribute("exceptionnels", exceptionnels);
        model.addAttribute("conges", conges);
        return "liste_conges";
    }
}
