package com.example.serving_web_content.controller;

import java.util.List;

// import com.example.serving_web_content.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.example.serving_web_content.model.Annonce;
import com.example.serving_web_content.repository.AnnonceRepository;

@Controller
public class TestController {
    
     @Autowired
    private AnnonceRepository annonceRepository;
    
     @GetMapping("/test-annonces")
    @ResponseBody
    public String testAnnonces() {
        List<Annonce> annonces = annonceRepository.findAll();
        
        StringBuilder result = new StringBuilder();
        result.append("<h1>Liste des annonces</h1>");
        result.append("<p>Nombre d'annonces: ").append(annonces != null ? annonces.size() : 0).append("</p>");
        
        if (annonces != null && !annonces.isEmpty()) {
            result.append("<ul>");
            for (Annonce annonce : annonces) {
                result.append("<li>")
                      .append(annonce.getTitre())
                      .append(" - ")
                      .append(annonce.getLocalisation())
                      .append(" - Recrute: ")
                      .append(annonce.isRecrute())
                      .append("</li>");
            }
            result.append("</ul>");
        }
        
        // Imprimer aussi dans la console
        System.out.println("Annonces trouvées: " + (annonces != null ? annonces.size() : 0));
        
        return result.toString();
    }
}