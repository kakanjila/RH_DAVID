package com.example.serving_web_content.controller.rh;

import com.example.serving_web_content.model.Profil;
import com.example.serving_web_content.model.rh.DocumentRH;
import com.example.serving_web_content.repository.ProfilRepository;
import com.example.serving_web_content.repository.rh.DocumentRHRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/rh/documents")
public class DocumentRHController {
    @Autowired
    private DocumentRHRepository documentRHRepository;

    @GetMapping
    public List<DocumentRH> getAllDocuments() {
        return documentRHRepository.findAll();
    }

    @GetMapping("/{id}")
    public DocumentRH getDocument(@PathVariable Long id) {
        return documentRHRepository.findById(id).orElse(null);
    }

    @PostMapping
    public DocumentRH createDocument(@RequestBody DocumentRH documentRH) {
        return documentRHRepository.save(documentRH);
    }

    @PutMapping("/{id}")
    public DocumentRH updateDocument(@PathVariable Long id, @RequestBody DocumentRH documentRH) {
        documentRH.setId(id);
        return documentRHRepository.save(documentRH);
    }

    @DeleteMapping("/{id}")
    public void deleteDocument(@PathVariable Long id) {
        documentRHRepository.deleteById(id);
    }

    @Autowired
    private DocumentRHRepository documentRepository;

    @Autowired
    private ProfilRepository profilRepository;

    // Liste des documents
    @GetMapping("/liste")
    public String listeDocuments(Model model) {
        List<DocumentRH> documents = documentRepository.findAll();
        model.addAttribute("documents", documents);
        return "rh/liste_documents"; // Vue HTML
    }

    // Formulaire upload
    @GetMapping("/form")
    public String formDocument(@RequestParam Long profilId, Model model) {
        DocumentRH document = new DocumentRH();
        Profil profil = profilRepository.findById(profilId).orElseThrow();
        document.setProfil(profil);
        model.addAttribute("document", document);
        return "rh/form_document"; // Vue HTML
    }

    // Sauvegarde avec upload
    @PostMapping("/save")
    public String saveDocument(@ModelAttribute DocumentRH document,
                               @RequestParam("fichier") MultipartFile fichier) throws IOException {
        if (!fichier.isEmpty()) {
            String fileName = fichier.getOriginalFilename();
            Path path = Paths.get("uploads/documents/" + fileName);
            Files.write(path, fichier.getBytes());
            document.setCheminFichier(fileName);
        }
        document.setDateAjout(LocalDate.now());
        documentRepository.save(document);
        return "redirect:/rh/document/liste";
    }
}
