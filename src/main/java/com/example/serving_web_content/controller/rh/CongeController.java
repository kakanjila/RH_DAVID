package com.example.serving_web_content.controller.rh;

import com.example.serving_web_content.model.rh.Conge;
import com.example.serving_web_content.repository.rh.CongeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/rh/conges")
public class CongeController {
    @Autowired
    private CongeRepository congeRepository;

    @GetMapping
    public List<Conge> getAllConges() {
        return congeRepository.findAll();
    }

    @GetMapping("/{id}")
    public Conge getConge(@PathVariable Long id) {
        return congeRepository.findById(id).orElse(null);
    }

    @PostMapping
    public Conge createConge(@RequestBody Conge conge) {
        conge.setStatut("demande");
        return congeRepository.save(conge);
    }

    @GetMapping("/calendrier/{profilId}")
    public List<Conge> getCongesCalendrier(@PathVariable Long profilId) {
        // Retourne tous les congés validés pour affichage dans le calendrier
        return congeRepository.findByProfilIdAndStatut(profilId, "valide");
    }

    @PostMapping("/demande")
    public Conge demanderConge(@RequestBody Conge conge) {
        conge.setStatut("demande");
        // Ici, on pourrait notifier le manager pour validation
        // notificationService.notifierManager(conge);
        return congeRepository.save(conge);
    }

    @PutMapping("/{id}/valider")
    public Conge validerConge(@PathVariable Long id) {
        Conge conge = congeRepository.findById(id).orElse(null);
        if (conge != null) {
            conge.setStatut("valide");
            // notificationService.notifierEmployeValidation(conge);
            return congeRepository.save(conge);
        }
        return null;
    }

    @PutMapping("/{id}/refuser")
    public Conge refuserConge(@PathVariable Long id) {
        Conge conge = congeRepository.findById(id).orElse(null);
        if (conge != null) {
            conge.setStatut("refuse");
            // notificationService.notifierEmployeRefus(conge);
            return congeRepository.save(conge);
        }
        return null;
    }

    @DeleteMapping("/{id}")
    public void deleteConge(@PathVariable Long id) {
        congeRepository.deleteById(id);
    }
}
