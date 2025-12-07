package com.example.serving_web_content.controller.rh;

import com.example.serving_web_content.model.rh.Presence;
import com.example.serving_web_content.repository.rh.PresenceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/rh/absences")
public class AbsenceController {
    @Autowired
    private PresenceRepository presenceRepository;

    @GetMapping
    public List<Presence> getAllAbsences() {
        // Retourne toutes les absences (type = "absence" ou "retard")
        return presenceRepository.findByTypeIn(List.of("absence", "retard"));
    }

    @GetMapping("/repetitions/{profilId}")
    public long countAbsencesRepetees(@PathVariable Long profilId) {
        // Compte le nombre d'absences pour un profil
        return presenceRepository.countByProfilIdAndType(profilId, "absence");
    }

    @GetMapping("/alertes/{profilId}")
    public boolean alerteAbsence(@PathVariable Long profilId) {
        // Déclenche une alerte si le nombre d'absences dépasse un seuil (ex: 3)
        long absences = presenceRepository.countByProfilIdAndType(profilId, "absence");
        return absences >= 3;
    }
}
