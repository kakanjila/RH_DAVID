package com.example.serving_web_content.controller.rh;

import com.example.serving_web_content.model.Profil;
import com.example.serving_web_content.repository.ProfilRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/rh/profils")
public class ProfilRhController {
    @Autowired
    private ProfilRepository profilRepository;

    @GetMapping
    public List<Profil> getAllProfils() {
        return profilRepository.findAll();
    }

    @GetMapping("/{id}")
    public Profil getProfil(@PathVariable Long id) {
        return profilRepository.findById(id).orElse(null);
    }

    @PostMapping
    public Profil createProfil(@RequestBody Profil profil) {
        return profilRepository.save(profil);
    }

    @PutMapping("/{id}")
    public Profil updateProfil(@PathVariable Long id, @RequestBody Profil profil) {
        profil.setId(id);
        return profilRepository.save(profil);
    }

    @DeleteMapping("/{id}")
    public void deleteProfil(@PathVariable Long id) {
        profilRepository.deleteById(id);
    }
}
