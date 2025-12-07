package com.example.serving_web_content.controller.rh;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.example.serving_web_content.model.Experience;
import com.example.serving_web_content.model.Profil;
import com.example.serving_web_content.repository.ProfilExperienceRepository;
import com.example.serving_web_content.repository.ProfilRepository;


@Controller
@RequestMapping("/rh/profil")
public class ProfilController {
    @Autowired
    private ProfilRepository profilRepository;
    @Autowired
    private ProfilExperienceRepository profilExperienceRepository;

    // Liste des employés
    @GetMapping("/liste")
    public String listeProfils(Model model) {
        List<Profil> profils = profilRepository.findAll();
        model.addAttribute("profils", profils);
        return "liste_profils"; // Vue HTML
    }

    @GetMapping("/{id}")
public String detailsProfil(@PathVariable Long id, Model model) {
    Profil profil = profilRepository.findById(id).orElseThrow();
    List<Experience> experiences = profilExperienceRepository.findExperiencesByProfilId(id);
    
    model.addAttribute("profil", profil);
    model.addAttribute("experiences", experiences);
    return "details_profil";
}
    // Formulaire création/édition
    @GetMapping("/form")
    public String formProfil(@RequestParam(required = false) Long id, Model model) {
        Profil profil = id != null ? profilRepository.findById(id).orElse(new Profil()) : new Profil();
        model.addAttribute("profil", profil);
        return "form_profil"; // Vue HTML
    }

    // Sauvegarde (avec upload photo/CV)
    @PostMapping("/save")
    public String saveProfil(@ModelAttribute Profil profil,
                             @RequestParam("photoFile") MultipartFile photoFile,
                             @RequestParam("cvFile") MultipartFile cvFile) throws IOException {
        if (!photoFile.isEmpty()) {
            String fileName = photoFile.getOriginalFilename();
            Path path = Paths.get("uploads/photos/" + fileName);
            Files.write(path, photoFile.getBytes());
            profil.setSary(fileName);
        }
        if (!cvFile.isEmpty()) {
            String fileName = cvFile.getOriginalFilename();
            Path path = Paths.get("uploads/cvs/" + fileName);
            Files.write(path, cvFile.getBytes());
            profil.setCv(fileName);
        }
        profilRepository.save(profil);
        return "redirect:/rh/profil/liste";
    }
}
