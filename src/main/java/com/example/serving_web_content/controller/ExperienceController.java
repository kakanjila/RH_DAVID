// package com.example.serving_web_content.controller;

// import com.example.serving_web_content.model.Experience;
// import com.example.serving_web_content.service.ExperienceService;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.annotation.*;

// import java.util.List;
// import java.util.Optional;

// @RestController
// @RequestMapping("/api/experiences")
// public class ExperienceController {

//     @Autowired
//     private ExperienceService experienceService;

//     @GetMapping
//     public List<Experience> getAllExperiences() {
//         return experienceService.getAllExperiences();
//     }

//     @GetMapping("/{id}")
//     public ResponseEntity<Experience> getExperienceById(@PathVariable Long id) {
//         Optional<Experience> experience = experienceService.getExperienceById(id);
//         return experience.map(ResponseEntity::ok)
//                         .orElse(ResponseEntity.notFound().build());
//     }

//     @PostMapping
//     public Experience createExperience(@RequestBody Experience experience) {
//         return experienceService.saveExperience(experience);
//     }

//     @PutMapping("/{id}")
//     public ResponseEntity<Experience> updateExperience(@PathVariable Long id, @RequestBody Experience experienceDetails) {
//         Optional<Experience> experience = experienceService.getExperienceById(id);
//         if (experience.isPresent()) {
//             Experience existingExperience = experience.get();
//             existingExperience.setPoste(experienceDetails.getPoste());
//             existingExperience.setEntreprise(experienceDetails.getEntreprise());
//             existingExperience.setDescription(experienceDetails.getDescription());
//             existingExperience.setDateDebut(experienceDetails.getDateDebut());
//             existingExperience.setDateFin(experienceDetails.getDateFin());
//             return ResponseEntity.ok(experienceService.saveExperience(existingExperience));
//         }
//         return ResponseEntity.notFound().build();
//     }

//     @DeleteMapping("/{id}")
//     public ResponseEntity<Void> deleteExperience(@PathVariable Long id) {
//         experienceService.deleteExperience(id);
//         return ResponseEntity.noContent().build();
//     }

//     @GetMapping("/search/poste")
//     public List<Experience> searchByPoste(@RequestParam String poste) {
//         return experienceService.getExperiencesByPoste(poste);
//     }

//     @GetMapping("/search/entreprise")
//     public List<Experience> searchByEntreprise(@RequestParam String entreprise) {
//         return experienceService.getExperiencesByEntreprise(entreprise);
//     }

//     @GetMapping("/current")
//     public List<Experience> getCurrentExperiences() {
//         return experienceService.getCurrentExperiences();
//     }
// }