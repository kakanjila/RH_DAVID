package com.example.serving_web_content.controller;


import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import com.example.serving_web_content.model.Annonce;
import com.example.serving_web_content.model.Diplome;
import com.example.serving_web_content.model.Branche;
import com.example.serving_web_content.model.Experience;
import com.example.serving_web_content.model.Langue;
import com.example.serving_web_content.service.AnnonceService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Optional;
import java.time.LocalDateTime;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.serving_web_content.model.NiveauLangue;
import com.example.serving_web_content.repository.DiplomeRepository;
import com.example.serving_web_content.repository.LangueRepository;
import com.example.serving_web_content.repository.AnnonceRepository;
import com.example.serving_web_content.repository.ExperienceRepository;
import com.example.serving_web_content.repository.BrancheRepository;
import com.example.serving_web_content.service.DiplomeService;
import com.example.serving_web_content.service.LangueService;

@Controller
public class AnnonceController {

    @Autowired
    private AnnonceService annonceService;

    @Autowired
    private AnnonceRepository annonceRepository;

     @Autowired
    private DiplomeService diplomeService;
    
    @Autowired
    private LangueService langueService;

    @Autowired
    private DiplomeRepository diplomeRepository;

    @Autowired
    private LangueRepository langueRepository;

    @Autowired
    private ExperienceRepository experienceRepository;

    @Autowired
    private BrancheRepository brancheRepository;

    // @Autowired
    // private AnnonceRepository annonceRepository;


@GetMapping("/")
public String listAnnonces(Model model) {
    List<Annonce> annonces = annonceRepository.getActive();
    // List<Annonce> annonces = annonceRepository.getActive();
    List<Diplome> diplomes = diplomeRepository.findAll();
    List<Langue> langues = langueRepository.findAll();
    List<Experience> experiences = experienceRepository.findAll();
    List<Branche> branches = brancheRepository.findAll();
    
    // Debug détaillé
    System.out.println("=== DEBUG ANNONCES ===");
    System.out.println("Nombre d'annonces: " + (annonces != null ? annonces.size() : "null"));
    
    if (annonces != null) {
        for (int i = 0; i < annonces.size(); i++) {
            Annonce a = annonces.get(i);
            System.out.println("Annonce " + i + ":");
            System.out.println("  ID: " + a.getId());
            System.out.println("  Titre: " + a.getTitre());
            System.out.println("  Localisation: " + a.getLocalisation());
            System.out.println("  Recrute: " + a.isRecrute());
            System.out.println("  Diplome: " + a.getDiplomeRequis().getNiveau().getLibelle());
            System.out.println("  Branche: " + (a.getBranche() != null ? a.getBranche().getNom() : "null"));
        }
    }
    
    model.addAttribute("annonces", annonces);
    model.addAttribute("diplomes", diplomes);
    model.addAttribute("langues", langues);
    model.addAttribute("experiences", experiences);
    model.addAttribute("branches", branches);
    return "Annonce";
}
    
@GetMapping("/annonces/{id}")
public String viewAnnonce(@PathVariable Long id, Model model) {
        Annonce annonce = annonceService.getAnnonceById(id);
        model.addAttribute("annonce", annonce);
        return "annonce-detail";
    }

    @GetMapping("/postuler/{id}")
    public String postuler(@PathVariable Long id, Model model) {
        Annonce annonce = annonceService.getAnnonceById(id);
        List<Diplome> diplome= diplomeService.getAllDiplomes();
        List<Langue> langue=langueService.getAllLangues();
        model.addAttribute("id_annonce", id);
        model.addAttribute("annonce", annonce);
        model.addAttribute("diplomes", diplome);
        model.addAttribute("langues",langue);
        System.out.println("langue"+langue.get(1).getNom());
        return "Postulation";
    }

    @GetMapping("/annonces_filtre")
    public String annonces_filtre(Model model,
        @RequestParam(required = false) Integer langue,
        @RequestParam(required = false) Integer diplome,
        @RequestParam (required = false)String localisation,
        @RequestParam(required = false) Integer experience,
        @RequestParam(required = false) Integer branche,
        @RequestParam(required = false) Boolean recrute ,
        RedirectAttributes redirectAttributes){
        List<Annonce> annonces=annonceRepository.findByFiltress(langue, diplome, localisation, branche, recrute, experience);
        model.addAttribute("annonces",annonces);

        return "Filtrage_annonce";
    }


    @GetMapping("/create")
public String showCreateForm(Model model) {
    Annonce annonce = new Annonce();
    model.addAttribute("annonce", annonce);
    
    List<Diplome> diplomes = diplomeRepository.findAll();
    List<Langue> langues = langueRepository.findAll();
    List<Branche> branches = brancheRepository.findAll();
    
    model.addAttribute("diplomes", diplomes);
    model.addAttribute("langues", langues);
    model.addAttribute("branches", branches);
    model.addAttribute("niveauxLangue", NiveauLangue.values());

    return "Create_annonce";
}

    @GetMapping("/save")
    public String saveAnnonce(
            @RequestParam String titre,
            @RequestParam String description,
            @RequestParam Long idBranche,
            @RequestParam(required = false) String localisation,
            @RequestParam(required = false) Long idDiplomeRequis,
            @RequestParam(required = false) Integer anneesExperienceRequises,
            @RequestParam(required = false) Long idLangueRequise,
            @RequestParam(required = false) NiveauLangue niveauLangueMinimum,
            @RequestParam(required = false) LocalDateTime dateFin,
            @RequestParam(required = false) boolean recrute,
            RedirectAttributes redirectAttributes) {
        
        try {
            Annonce annonce = new Annonce();
            annonce.setTitre(titre);
            annonce.setDescription(description);
            
            // Récupérer et définir la branche
            Optional<Branche> brancheOpt = brancheRepository.findById(idBranche);
            if (brancheOpt.isPresent()) {
                annonce.setBranche(brancheOpt.get());
            } else {
                redirectAttributes.addFlashAttribute("error", "Branche invalide");
                return "Annonce";
            }
            
            annonce.setLocalisation(localisation);
            
            // Définir le diplôme requis si fourni
            if (idDiplomeRequis != null) {
                Optional<Diplome> diplomeOpt = diplomeRepository.findById(idDiplomeRequis);
                diplomeOpt.ifPresent(annonce::setDiplomeRequis);
            }
            
            annonce.setAnneesExperienceRequises(anneesExperienceRequises != null ? anneesExperienceRequises : 0);
            
            // Définir la langue requise si fournie
            if (idLangueRequise != null) {
                Optional<Langue> langueOpt = langueRepository.findById(idLangueRequise);
                langueOpt.ifPresent(annonce::setLangueRequise);
            }
            
            annonce.setNiveauLangueMinimum(niveauLangueMinimum);
            
            // Convertir et définir la date de fin si fournie
           
            annonce.setDateFin(dateFin);
            annonce.setRecrute(true);
            
            annonceRepository.save(annonce);
            redirectAttributes.addFlashAttribute("success", "Annonce créée avec succès!");
            return "Acceuil_admin";
            
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Erreur lors de la création de l'annonce: " + e.getMessage());
            return "Acceuil_admin";
        }
    }

    
    

}