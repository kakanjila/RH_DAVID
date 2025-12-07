// package com.example.serving_web_content.controller;

// import java.io.IOException;
// import java.nio.charset.StandardCharsets;
// import java.time.LocalDate;
// import java.time.LocalDateTime;
// import java.util.ArrayList;
// import java.util.HashMap;
// import java.util.List;
// import java.util.Map;
// import java.util.Optional;
// import java.util.Random;

// import org.apache.commons.io.output.ByteArrayOutputStream;
// import org.apache.poi.ss.usermodel.Cell;
// import org.apache.poi.ss.usermodel.CellStyle;
// import org.apache.poi.ss.usermodel.FillPatternType;
// import org.apache.poi.ss.usermodel.Font;
// import org.apache.poi.ss.usermodel.IndexedColors;
// import org.apache.poi.ss.usermodel.Row;
// import org.apache.poi.ss.usermodel.Sheet;
// import org.apache.poi.ss.usermodel.Workbook;
// import org.apache.poi.xssf.usermodel.XSSFWorkbook;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.format.annotation.DateTimeFormat;
// import org.springframework.http.HttpHeaders;
// import org.springframework.http.MediaType;
// import org.springframework.http.ResponseEntity;
// import org.springframework.stereotype.Controller;
// import org.springframework.web.bind.annotation.GetMapping;
// import org.springframework.web.bind.annotation.PathVariable;
// import org.springframework.web.bind.annotation.PostMapping;
// import org.springframework.web.bind.annotation.RequestMapping;
// import org.springframework.web.bind.annotation.RequestParam;
// import org.springframework.web.multipart.MultipartFile;
// import org.springframework.web.servlet.mvc.support.RedirectAttributes;

// import com.example.serving_web_content.service.CandidatureService;

// import jakarta.servlet.http.HttpSession;

// import com.example.serving_web_content.repository.*;
// import com.example.serving_web_content.model.*;

// import org.springframework.ui.Model;

// @Controller
// @RequestMapping("/profil")
// public class ProfilController {

//     @Autowired
//     private ProfilRepository profilRepository;

//     @Autowired
//     private CandidatureService candidatureService;

//     @Autowired
//     private DiplomeRepository diplomeRepository;

//     @Autowired
//     private ExperienceRepository experienceRepository;

//     @Autowired
//     private LangueRepository langueRepository;

//     @Autowired
//     private ProfilDiplomeRepository profilDiplomeRepository;

//     @Autowired
//     private ProfilExperienceRepository profilExperienceRepository;

//     @Autowired
//     private ProfilLangueRepository profilLangueRepository;

//     @Autowired
//     private AnnonceRepository annonceRepository;

//     @Autowired
//     private CandidatRepository candidatRepository;

//     @Autowired
//     private QCMRepository qcmRepository;

//     @Autowired
//     private TestQCMRepository testQCMRepository;

//     @Autowired
//     private TestQCMReponseRepository testQCMReponseRepository;

//     @Autowired
//     private CandidatQualifieRepository candidatQualifieRepository;

//     @Autowired
//     private EntretienRepository entretienRepository;

//     @Autowired
//     private RoleRepository roleRepository;

//     @Autowired
//     private UserRepository userRepository;


//     @PostMapping("/creer-avec-csv")
// public String creerProfilAvecCSV(
//         @RequestParam("csvFile") MultipartFile csvFile,
//         @RequestParam(required = false) Long id_annonce,
//         RedirectAttributes redirectAttributes,
//         HttpSession session) {
    
//     try {
//         if (csvFile.isEmpty()) {
//             redirectAttributes.addFlashAttribute("erreur", "Veuillez sélectionner un fichier CSV");
//             return "redirect:/postuler/" + id_annonce;
//         }

//         // Parser le CSV
//         Map<String, Object> csvData = parseCSVFile(csvFile);
        
//         // Stocker les données CSV en session pour les réutiliser
//         session.setAttribute("csvData", csvData);
//         session.setAttribute("id_annonce", id_annonce);
        
//         redirectAttributes.addFlashAttribute("success", "Fichier CSV importé avec succès! Veuillez vérifier et soumettre le formulaire.");
//         return "redirect:/postuler/" + id_annonce;
        
//     } catch (Exception e) {
//         redirectAttributes.addFlashAttribute("erreur", "Erreur lors de l'import du CSV: " + e.getMessage());
//         return "redirect:/postuler/" + id_annonce;
//     }
// }

// // Méthode pour parser le fichier CSV
// private Map<String, Object> parseCSVFile(MultipartFile file) throws Exception {
//     Map<String, Object> data = new HashMap<>();
//     List<Map<String, String>> diplomes = new ArrayList<>();
//     List<Map<String, String>> experiences = new ArrayList<>();
//     List<Map<String, String>> langues = new ArrayList<>();

//     String content = new String(file.getBytes(), StandardCharsets.UTF_8);
//     String[] lines = content.split("\n");
    
//     String currentSection = "";
    
//     for (String line : lines) {
//         line = line.trim();
//         if (line.isEmpty()) continue;
        
//         String[] cells = line.split("\t");
        
//         // Détection des sections
//         if (line.toUpperCase().contains("INFORMATIONS PERSONNELLES")) {
//             currentSection = "informations";
//             continue;
//         } else if (line.toUpperCase().contains("DIPLÔMES") || line.toUpperCase().contains("DIPLOMES")) {
//             currentSection = "diplomes";
//             continue;
//         } else if (line.toUpperCase().contains("EXPÉRIENCES") || line.toUpperCase().contains("EXPERIENCES")) {
//             currentSection = "experiences";
//             continue;
//         } else if (line.toUpperCase().contains("LANGUES")) {
//             currentSection = "langues";
//             continue;
//         }

//         // Traitement des données
//         switch (currentSection) {
//             case "informations":
//                 if (cells.length >= 2 && !cells[0].toUpperCase().contains("INFORMATIONS")) {
//                     String key = cells[0].toLowerCase().replace(" ", "_");
//                     data.put(key, cells[1]);
//                 }
//                 break;
                
//             case "diplomes":
//                 if (cells.length >= 3 && !cells[0].equals("Diplôme")) {
//                     Map<String, String> diplome = new HashMap<>();
//                     diplome.put("diplome", cells[0]);
//                     diplome.put("annee", cells.length > 1 ? cells[1] : "");
//                     diplome.put("etablissement", cells.length > 2 ? cells[2] : "");
//                     diplomes.add(diplome);
//                 }
//                 break;
                
//             case "experiences":
//                 if (cells.length >= 2 && !cells[0].equals("Poste")) {
//                     Map<String, String> experience = new HashMap<>();
//                     experience.put("poste", cells[0]);
//                     experience.put("entreprise", cells.length > 1 ? cells[1] : "");
//                     experience.put("date_debut", cells.length > 2 ? cells[2] : "");
//                     experience.put("date_fin", cells.length > 3 ? cells[3] : "");
//                     experience.put("description", cells.length > 4 ? cells[4] : "");
//                     experiences.add(experience);
//                 }
//                 break;
                
//             case "langues":
//                 if (cells.length >= 2 && !cells[0].equals("Langue")) {
//                     Map<String, String> langue = new HashMap<>();
//                     langue.put("langue", cells[0]);
//                     langue.put("niveau", cells.length > 1 ? cells[1] : "");
//                     langues.add(langue);
//                 }
//                 break;
//         }
//     }
    
//     data.put("diplomes", diplomes);
//     data.put("experiences", experiences);
//     data.put("langues", langues);
    
//     return data;
// }

//     @PostMapping("/creer")
//     public String creerProfil(
//             Model model,
//             @RequestParam String nom,
//             @RequestParam String prenom,
//             @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate ddn,
//             @RequestParam String email,
//             @RequestParam(required = false) String telephone,
//             @RequestParam(required = false) String localisation,
//             @RequestParam(required = false) MultipartFile photo,
//             @RequestParam(required = false) MultipartFile cv,
//             @RequestParam(required = false) Long diplomes,
//             @RequestParam(required = false) Integer anneesDiplomes,
//             @RequestParam(required = false) String etablissementsDiplomes,
//             @RequestParam(required = false) Long langues,
//             @RequestParam(required = false) String niveauxLangues,
//             @RequestParam(required = false) LocalDate date_debut,
//             @RequestParam(required = false) LocalDate date_fin,
//             @RequestParam(required = false) String Description,
//             @RequestParam(required = false) String poste,
//             @RequestParam(required = false) String entreprise,
//             @RequestParam(required = false) Long id_annonce,
//             RedirectAttributes redirectAttributes) {

//         try {
//             System.out.println("=== DEBUT CREATION PROFIL ===");

//             // Vérifier si un profil avec cet email existe déjà
//             Optional<Profil> profilExistant = profilRepository.findByEmail(email);
//             if (profilExistant.isPresent()) {
//                 redirectAttributes.addFlashAttribute("erreur", "Un profil avec cet email existe déjà.");
//                 return "redirect:/postuler/"+id_annonce;
//             }

//             // **CORRECTION 1: Créer le profil de base d'abord**
//             Profil profil = new Profil();
//             profil.setDdn(ddn);
//             profil.setEmail(email);
//             profil.setLocalisation(localisation);
//             profil.setNom(nom);
//             profil.setPrenom(prenom);
//             profil.setTelephone(telephone);
//             profil.setDateCreation(LocalDateTime.now());

//             // Gestion de la photo
//             if (photo != null && !photo.isEmpty()) {
//                 profil.setSary(photo.getOriginalFilename());
//                 // **CORRECTION: Sauvegarder le fichier physiquement**
//                 // String photoPath = fileStorageService.storeFile(photo);
//                 // profil.setSary(photoPath);
//             }

//             // Gestion du CV
//             if (cv != null && !cv.isEmpty()) {
//                 profil.setCv(cv.getOriginalFilename());
//                 // **CORRECTION: Sauvegarder le fichier physiquement**
//                 // String cvPath = fileStorageService.storeFile(cv);
//                 // profil.setCv(cvPath);
//             }

//             Profil profilSauvegarde = profilRepository.save(profil);
//             System.out.println("Profil créé avec ID: " + profilSauvegarde.getId());

//             // **CORRECTION 2: Créer l'utilisateur IMMÉDIATEMENT après le profil**
//             User user = new User();
//             user.setDateCreation(LocalDateTime.now());
//             user.setLogin(email);

//             // **CORRECTION 3: Générer un mot de passe sécurisé au lieu d'utiliser le nom**
//             String motDePasseGenere = generateSecurePassword();
//             user.setMdp(profilSauvegarde.getNom());

//             user.setProfil(profilSauvegarde);

//             // **CORRECTION 4: Gérer le rôle plus proprement**
//             Optional<Role> roleCandidat = roleRepository.findRoleCandidat().stream().findFirst();
//             if (roleCandidat.isPresent()) {
//                 user.setRole(roleCandidat.get());
//             } else {
//                 throw new RuntimeException("Rôle candidat non trouvé");
//             }

//             User userSauvegarde = userRepository.save(user);
//             System.out.println("Utilisateur créé avec ID: " + userSauvegarde.getId());

//             // **CORRECTION 5: Gérer les diplômes (liste au lieu d'un seul)**
//             if (diplomes != null) {
//                 Optional<Diplome> diplomeOpt = diplomeRepository.findById(diplomes);
//                 if (diplomeOpt.isPresent()) {
//                     ProfilDiplome profilDiplome = new ProfilDiplome();
//                     profilDiplome.setProfil(profilSauvegarde);
//                     profilDiplome.setDiplome(diplomeOpt.get());
//                     profilDiplome.setAnneeObtention(anneesDiplomes);
//                     profilDiplome.setEtablissement(etablissementsDiplomes);
//                     profilDiplomeRepository.save(profilDiplome);
//                     System.out.println("Diplôme ajouté: " + diplomeOpt.get().getNiveau());
//                 }
//             }

//             // **CORRECTION 6: Gérer les expériences**
//             if (poste != null && entreprise != null && date_debut != null) {
//                 Experience experience = new Experience();
//                 experience.setDateDebut(date_debut);
//                 experience.setDateFin(date_fin);
//                 experience.setDescription(Description);
//                 experience.setEntreprise(entreprise);
//                 experience.setPoste(poste);

//                 Experience experienceSauvegardee = experienceRepository.save(experience);

//                 ProfilExperience profilExperience = new ProfilExperience();
//                 profilExperience.setProfil(profilSauvegarde);
//                 profilExperience.setExperience(experienceSauvegardee);
//                 profilExperienceRepository.save(profilExperience);
//                 System.out.println("Expérience ajoutée: " + poste);
//             }

//             // **CORRECTION 7: Gérer les langues**
//             if (langues != null && niveauxLangues != null) {
//                 Optional<Langue> langueOpt = langueRepository.findById(langues);
//                 if (langueOpt.isPresent()) {
//                     try {
//                         NiveauLangue niveauEnum = NiveauLangue.valueOf(niveauxLangues.toUpperCase());
//                         ProfilLangue profilLangue = new ProfilLangue();
//                         profilLangue.setProfil(profilSauvegarde);
//                         profilLangue.setLangue(langueOpt.get());
//                         profilLangue.setNiveau(niveauEnum);
//                         profilLangueRepository.save(profilLangue);
//                         System.out.println("Langue ajoutée: " + langueOpt.get().getNom());
//                     } catch (IllegalArgumentException e) {
//                         System.out.println("Erreur conversion niveau langue: " + niveauxLangues);
//                     }
//                 }
//             }

//             // **CORRECTION 8: Gérer la candidature (SI id_annonce est fourni)**
//             if (id_annonce != null) {
//                 Optional<Annonce> annonceOpt = annonceRepository.findById(id_annonce);
//                 if (annonceOpt.isPresent()) {
//                     Candidature candidature = new Candidature();
//                     candidature.setAnnonce(annonceOpt.get());
//                     candidature.setProfil(profilSauvegarde);
//                     candidature.setStatut(StatutCandidature.EN_ATTENTE);
//                     candidature.setDateCandidature(LocalDateTime.now());

//                     Candidature candidatureSauvegardee = candidatRepository.save(candidature);
//                     System.out.println("Candidature créée avec ID: " + candidatureSauvegardee.getId());

//                     // Classification du candidat
//                     boolean estQualifie = classifierCandidat(profilSauvegarde, annonceOpt.get());

//                     if (estQualifie) {
//                         // Candidat qualifié - créer entrée candidat qualifié
//                         CandidatQualifie candidatQualifie = new CandidatQualifie();
//                         candidatQualifie.setCandidature(candidatureSauvegardee);
//                         candidatQualifie.setAnnonce(annonceOpt.get());
//                         candidatQualifie.setProfil(profilSauvegarde);
//                         candidatQualifie.setMotifQualification("Correspondance des critères principaux");
//                         candidatQualifie.setDateQualification(LocalDateTime.now());
//                         candidatQualifieRepository.save(candidatQualifie);

//                         // Préparer le QCM
//                         Long idBranche = getBrancheIdFromAnnonce(annonceOpt.get());
//                         List<QCM> qcmList = qcmRepository.findRandomByBrancheId(idBranche);

//                         model.addAttribute("qcmList", qcmList);
//                         model.addAttribute("annonce", annonceOpt.get());
//                         model.addAttribute("idCandidature", candidatureSauvegardee.getId());
//                         model.addAttribute("emailCandidat", email);
//                         model.addAttribute("motDePasse", motDePasseGenere);

//                         envoyerEmailIdentifiants(email, motDePasseGenere, annonceOpt.get().getTitre());

//                         return "qcm"; // Rediriger vers le QCM

//                     } else {
//                         // Candidat NON qualifié - rejeter la candidature
//                         // CORRECTION: Mettre à jour le statut de la candidature actuelle
//                         candidatureService.changerStatutCandidature(candidatureSauvegardee.getId(), StatutCandidature.REJETE,
//                                 "Non qualification aux critères principaux",
//                                 null);

//                         // CORRECTION: Si vous voulez rejeter TOUTES ses candidatures, utilisez :
//                         // candidatQualifieRepository.rejeterCandidaturesByProfilId(profilSauvegarde.getId());
//                         redirectAttributes.addFlashAttribute("message",
//                                 "Votre candidature a été enregistrée mais ne correspond pas aux critères requis.");

//                         envoyerEmailIdentifiants(email, motDePasseGenere, annonceOpt.get().getTitre());

//                         return "redirect:/Annonce";
//                     }
//                 }
//             } else {
//                 // Cas: Création de profil sans candidature immédiate
//                 envoyerEmailIdentifiants(email, motDePasseGenere, "votre compte candidat");
//                 redirectAttributes.addFlashAttribute("success",
//                         "Profil créé avec succès! Vos identifiants ont été envoyés à " + email);
//                 return "connexion";
//             }

//             System.out.println("=== FIN CREATION PROFIL - SUCCES ===");
//             redirectAttributes.addFlashAttribute("success",
//                     "Profil créé avec succès! Vos identifiants ont été envoyés à " + email);
//             return "connexion";

//         } catch (Exception e) {
//             System.out.println("=== ERREUR DANS CREATION PROFIL ===");
//             e.printStackTrace();
//             redirectAttributes.addFlashAttribute("erreur",
//                     "Une erreur s'est produite lors de la création du profil: " + e.getMessage());
//             return "creer-profil";
//         }
//     }

// // **CORRECTION 12: Méthodes utilitaires ajoutées**
//     private String generateSecurePassword() {
//         String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789!@#$%";
//         StringBuilder password = new StringBuilder();
//         Random random = new Random();
//         for (int i = 0; i < 10; i++) {
//             password.append(chars.charAt(random.nextInt(chars.length())));
//         }
//         return password.toString();
//     }

//     private Long getBrancheIdFromAnnonce(Annonce annonce) {
//         if (annonce.getDiplomeRequis() != null && annonce.getDiplomeRequis().getBranche() != null) {
//             return annonce.getDiplomeRequis().getBranche().getId();
//         } else if (annonce.getBranche() != null) {
//             return annonce.getBranche().getId();
//         }
//         return 1L; // Valeur par défaut
//     }

//     private void envoyerEmailIdentifiants(String email, String motDePasse, String poste) {
//         try {
//             String sujet = "Vos identifiants de connexion";
//             String message = String.format(
//                     "Bonjour,\n\n"
//                     + "Votre compte candidat a été créé avec succès.\n"
//                     + "Poste: %s\n\n"
//                     + "Vos identifiants:\n"
//                     + "Email: %s\n"
//                     + "Mot de passe: %s\n\n"
//                     + "Connectez-vous pour suivre vos candidatures:\n"
//                     + "http://votresite.com/connexion\n\n"
//                     + "Cordialement,\nL'équipe Recrutement",
//                     poste, email, motDePasse
//             );

//             // emailService.sendEmail(email, sujet, message);
//             System.out.println("Email à envoyer: " + message);
//         } catch (Exception e) {
//             System.out.println("Erreur envoi email: " + e.getMessage());
//         }
//     }

//     @GetMapping("/qcm/{candidatureId}")
//     public String afficherQcm(@PathVariable Long candidatureId, Model model) {
//         Optional<Candidature> candidature = candidatRepository.findById(candidatureId);
//         if (!candidature.isPresent()) {
//             return "Annonce";
//         }

//         // Récupérer les questions QCM liées à la branche de l'annonce
//         List<QCM> questions = qcmRepository.findByBrancheId(
//                 candidature.get().getAnnonce().getBranche().getId()
//         );

//         model.addAttribute("questions", questions);
//         model.addAttribute("candidatureId", candidatureId);

//         return "qcm";
//     }

//     private boolean classifierCandidat(Profil profil, Annonce annonce) {
//         System.out.println("=== DEBUT CLASSIFICATION CANDIDAT ===");
//         System.out.println("DEBUG - Profil ID: " + profil.getId() + ", Nom: " + profil.getNom() + " " + profil.getPrenom());
//         System.out.println("DEBUG - Annonce ID: " + annonce.getId() + ", Titre: " + annonce.getTitre());

//         // 1. Vérification de la langue
//         if (annonce.getLangueRequise() != null) {
//             System.out.println("DEBUG - Vérification langue requise: " + annonce.getLangueRequise().getNom()
//                     + ", niveau minimum: " + annonce.getNiveauLangueMinimum().getLibelle());

//             int result = profilLangueRepository.existsByProfilAndLangueAndNiveauGreaterThanEqual(
//                     profil.getId(),
//                     annonce.getLangueRequise().getId(),
//                     annonce.getNiveauLangueMinimum().getLibelle()
//             );

//             System.out.println("DEBUG - Résultat requête langue (int): " + result);

//             boolean langueMatch = result > 0;
//             System.out.println("DEBUG - Langue match: " + langueMatch);

//             if (!langueMatch) {
//                 System.out.println("DEBUG - ❌ Candidat rejeté: ne satisfait pas les critères linguistiques");
//                 System.out.println("=== FIN CLASSIFICATION CANDIDAT ===");
//                 return false;
//             }
//             System.out.println("DEBUG - ✅ Critère linguistique satisfait");
//         } else {
//             System.out.println("DEBUG - Aucune langue requise pour cette annonce");
//         }

//         // 2. Vérification du diplôme
//         if (annonce.getDiplomeRequis() != null) {
//             System.out.println("DEBUG - Vérification diplôme requis: " + annonce.getDiplomeRequis().getNiveau()
//                     + ", ordre niveau: " + annonce.getDiplomeRequis().getOrdreNiveau());

//             boolean diplomeMatch = profilDiplomeRepository.existsByProfilAndDiplomeWithNiveauMinimum(
//                     profil.getId(),
//                     annonce.getDiplomeRequis().getId(),
//                     annonce.getDiplomeRequis().getOrdreNiveau()
//             );

//             System.out.println("DEBUG - Diplôme match: " + diplomeMatch);

//             if (!diplomeMatch) {
//                 System.out.println("DEBUG - ❌ Candidat rejeté: ne satisfait pas les critères de diplôme");
//                 System.out.println("=== FIN CLASSIFICATION CANDIDAT ===");
//                 return false;
//             }
//             System.out.println("DEBUG - ✅ Critère diplôme satisfait");
//         } else {
//             System.out.println("DEBUG - Aucun diplôme requis pour cette annonce");
//         }

//         // 3. Vérification de l'expérience
//         if (annonce.getAnneesExperienceRequises() > 0) {
//             System.out.println("DEBUG - Vérification expérience requise: " + annonce.getAnneesExperienceRequises() + " ans");

//             Double anneesExperience = experienceRepository.calculerAnneesExperience(profil.getId());
//             System.out.println("DEBUG - Expérience du candidat: " + anneesExperience + " ans");

//             if (anneesExperience < annonce.getAnneesExperienceRequises()) {
//                 System.out.println("DEBUG - ❌ Candidat rejeté: expérience insuffisante");
//                 System.out.println("=== FIN CLASSIFICATION CANDIDAT ===");
//                 return false;
//             }
//             System.out.println("DEBUG - ✅ Critère expérience satisfait");
//         } else {
//             System.out.println("DEBUG - Aucune expérience requise pour cette annonce");
//         }

//         // 4. Vérification de la localisation (optionnelle)
//         if (annonce.getLocalisation() != null && !annonce.getLocalisation().isEmpty()) {
//             System.out.println("DEBUG - Vérification localisation: annonce=" + annonce.getLocalisation()
//                     + ", candidat=" + profil.getLocalisation());

//             boolean localisationMatch = annonce.getLocalisation().equalsIgnoreCase(profil.getLocalisation());
//             System.out.println("DEBUG - Localisation match: " + localisationMatch);

//             // Vous pouvez rendre ce critère optionnel selon vos besoins
//             if (!localisationMatch) {
//                 System.out.println("DEBUG - ⚠️  Localisation non correspondante (critère optionnel)");
//             } else {
//                 System.out.println("DEBUG - ✅ Critère localisation satisfait");
//             }
//         } else {
//             System.out.println("DEBUG - Aucune localisation spécifiée pour cette annonce");
//         }

//         System.out.println("DEBUG - ✅✅✅ CANDIDAT QUALIFIÉ - Tous les critères sont satisfaits");
//         System.out.println("=== FIN CLASSIFICATION CANDIDAT ===");
//         return true;
//     }

//     @GetMapping("/submit-qcm")
//     public String submitQcm(Model model,
//             @RequestParam Long idCandidature,
//             @RequestParam Map<String, String> allParams,
//             RedirectAttributes redirectAttributes) {

//         try {
//             System.out.println("=== DEBUT SOUMISSION QCM ===");
//             System.out.println("DEBUG - idCandidature: " + idCandidature);

//             // Récupérer ou créer le TestQcm
//             Optional<Candidature> candidatureOpt = candidatRepository.findById(idCandidature);
//             if (!candidatureOpt.isPresent()) {
//                 System.out.println("DEBUG - Candidature non trouvée avec ID: " + idCandidature);
//                 redirectAttributes.addFlashAttribute("erreur", "Candidature introuvable.");
//                 return "erreur_qcm";
//             }

//             Candidature candidature = candidatureOpt.get();

//             // Créer un nouveau TestQcm
//             TestQCM testQcm = new TestQCM();
//             testQcm.setCandidature(candidature);
//             testQcm.setDateTest(LocalDateTime.now());
//             testQcm = testQCMRepository.save(testQcm);

//             System.out.println("DEBUG - Nouveau TestQcm créé avec ID: " + testQcm.getId());

//             int score = 0;
//             int totalQuestions = 0;

//             // Parcourir tous les paramètres pour trouver les réponses
//             for (Map.Entry<String, String> entry : allParams.entrySet()) {
//                 if (entry.getKey().startsWith("reponse_")) {
//                     String qcmIdStr = entry.getKey().substring(8); // Enlever "reponse_"
//                     Long qcmId = Long.parseLong(qcmIdStr);
//                     String reponseCandidate = entry.getValue();
//                     reponseCandidate = reponseCandidate
//                             .replaceAll("\\[", "")
//                             .replaceAll("\\]", "")
//                             .replaceAll("\"", "")
//                             .replaceAll("^\\s+", "")
//                             .replaceAll("\\s+$", "")
//                             .trim();

//                     System.out.println("DEBUG - Réponse nettoyée: '" + reponseCandidate + "'");

//                     System.out.println("DEBUG - Question ID: " + qcmId + ", Réponse: " + reponseCandidate);

//                     // Récupérer la question QCM
//                     Optional<QCM> qcmOpt = qcmRepository.findById(qcmId);
//                     if (qcmOpt.isPresent()) {
//                         QCM qcm = qcmOpt.get();
//                         totalQuestions++;

//                         // Vérifier si la réponse est correcte
//                         boolean isCorrect = qcm.getReponseCorrecte().equalsIgnoreCase(reponseCandidate);
//                         System.out.println("DEBUG - Réponse correcte: " + qcm.getReponseCorrecte() + ", Correct: " + isCorrect);

//                         if (isCorrect) {
//                             score++;
//                         }

//                         // Sauvegarder la réponse du candidat
//                         TestQCMReponse testReponse = new TestQCMReponse();
//                         testReponse.setTest(testQcm);
//                         testReponse.setQcm(qcm);
//                         testReponse.setReponseCandidate(reponseCandidate);
//                         testReponse.setCorrect(Boolean.valueOf(isCorrect));

//                         testQCMReponseRepository.save(testReponse);
//                         System.out.println("DEBUG - Réponse sauvegardée pour question ID: " + qcmId);
//                     }
//                 }
//             }

//             // Mettre à jour le score du test
//             testQcm.setScore(score);
//             testQCMRepository.save(testQcm);

//             System.out.println("DEBUG - Score final: " + score + "/" + totalQuestions);

//             // Déterminer si le candidat a réussi le test (seuil à 70%)
//             boolean testReussi = totalQuestions > 0 && (double) score / totalQuestions >= 0.7;
//             System.out.println("DEBUG - Test réussi: " + testReussi);

//             // Mettre à jour le statut de la candidature
//             if (testReussi) {
//                 candidatureService.changerStatutCandidature(candidature.getId(), StatutCandidature.ENTRETIEN,
//                         "Vous avez passer le test de QCM",
//                         null);
//                 candidature.setStatut(StatutCandidature.ENTRETIEN);
//                 model.addAttribute("success", "Félicitations ! Vous avez réussi le test technique.");
//                 Entretien entretien = creerEntretien(candidature);
//                 if (entretien != null) {
//                     model.addAttribute("entretien", entretien);
//                 }

//             } else {
//                 candidatureService.changerStatutCandidature(candidature.getId(), StatutCandidature.REJETE,
//                         "N'as pas reussi les qcm",
//                         null);
//                 // candidature.setStatut(StatutCandidature.REJETE);
//                 model.addAttribute("message", "Malheureusement, vous n'avez pas atteint le score requis au test technique.");
//             }

//             candidatRepository.save(candidature);
//             System.out.println("DEBUG - Statut candidature mis à jour: " + candidature.getStatut());

//             System.out.println("=== FIN SOUMISSION QCM - SUCCÈS ===");
//             return "resultats_candidature";

//         } catch (Exception e) {
//             System.out.println("=== ERREUR SOUMISSION QCM ===");
//             System.out.println("DEBUG - Erreur: " + e.getMessage());
//             e.printStackTrace();

//             redirectAttributes.addFlashAttribute("erreur", "Une erreur s'est produite lors de la soumission du test: " + e.getMessage());
//             return "erreur";
//         }
//     }

//     private Entretien creerEntretien(Candidature candidature) {
//         try {
//             System.out.println("DEBUG - Création de l'entretien pour candidature ID: " + candidature.getId());

//             // Récupérer l'annonce associée
//             Annonce annonce = candidature.getAnnonce();
//             if (annonce == null) {
//                 System.out.println("DEBUG - Aucune annonce associée à la candidature");
//                 return null;
//             }

//             // Calculer la date de début (jour suivant la fin de l'annonce à 9h)
//             LocalDateTime dateFinAnnonce = annonce.getDateFin();
//             if (dateFinAnnonce == null) {
//                 dateFinAnnonce = LocalDateTime.now().plusDays(7); // Fallback
//             }

//             // Calculer la date de début (le lendemain à 9h)
//             LocalDateTime dateDebutEntretien = calculerProchaineDisponibilite(dateFinAnnonce);

//             // Calculer la date de fin (1 heure après)
//             LocalDateTime dateFinEntretien = dateDebutEntretien.plusHours(1);

//             // Créer l'entretien
//             Entretien entretien = new Entretien();
//             entretien.setCandidature(candidature);
//             entretien.setDatetimeDebut(dateDebutEntretien);
//             entretien.setDatetimeFin(dateFinEntretien);
//             entretien.setLieu("En ligne"); // ou autre lieu par défaut
//             entretien.setNotes("Bien passe"); // ou autre lieu par défaut
//             // entretien.setStatut( StatutEntretien. planifie); // Statut initial

//             // Sauvegarder l'entretien
//             entretienRepository.save(entretien);

//             System.out.println("DEBUG - Entretien créé avec ID: " + entretien.getId());
//             System.out.println("DEBUG - Date début: " + dateDebutEntretien);
//             System.out.println("DEBUG - Date fin: " + dateFinEntretien);

//             return entretien;

//         } catch (Exception e) {
//             System.out.println("DEBUG - Erreur lors de la création de l'entretien: " + e.getMessage());
//             e.printStackTrace();
//             return null;
//         }
//     }

//     private LocalDateTime calculerProchaineDisponibilite(LocalDateTime dateFinAnnonce) {
//         // Le premier entretien est le lendemain de la fin de l'annonce à 9h
//         LocalDateTime prochaineDisponibilite = dateFinAnnonce.plusDays(1)
//                 .withHour(9)
//                 .withMinute(0)
//                 .withSecond(0)
//                 .withNano(0);

//         Annonce c = null;
//         // Vérifier s'il y a déjà des entretiens planifiés pour cette annonce
//         List<Entretien> entretiensExistants = entretienRepository.findByCandidatureAnnonceOrderByDatetimeDebut(c);

//         if (entretiensExistants.isEmpty()) {
//             return prochaineDisponibilite; // Premier entretien
//         }

//         // Trouver le dernier entretien planifié
//         Entretien dernierEntretien = entretiensExistants.get(entretiensExistants.size() - 1);
//         LocalDateTime finDernierEntretien = dernierEntretien.getDatetimeFin();

//         // Si la prochaine disponibilité est après le dernier entretien, l'utiliser
//         if (prochaineDisponibilite.isAfter(finDernierEntretien)) {
//             return prochaineDisponibilite;
//         }

//         // Sinon, planifier après la fin du dernier entretien
//         return finDernierEntretien.plusMinutes(30); // 30 minutes après le dernier entretien
//     }

//     @PostMapping("/export-excel")
// public ResponseEntity<byte[]> exportExcel(
//         @RequestParam String nom,
//         @RequestParam String prenom,
//         @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate ddn,
//         @RequestParam String email,
//         @RequestParam(required = false) String telephone,
//         @RequestParam(required = false) String localisation,
//         @RequestParam(required = false) List<Long> diplomes,
//         @RequestParam(required = false) List<Integer> anneesDiplomes,
//         @RequestParam(required = false) List<String> etablissementsDiplomes,
//         @RequestParam(required = false) List<String> poste,
//         @RequestParam(required = false) List<String> entreprise,
//         @RequestParam(required = false) List<LocalDate> date_debut,
//         @RequestParam(required = false) List<LocalDate> date_fin,
//         @RequestParam(required = false) List<String> Description,
//         @RequestParam(required = false) List<Long> langues,
//         @RequestParam(required = false) List<String> niveauxLangues) throws IOException {

//     try {
//         System.out.println("=== DEBUT EXPORT EXCEL ===");
//         System.out.println("Nom: " + nom + ", Prénom: " + prenom + ", Email: " + email);

//         Workbook workbook = new XSSFWorkbook();
//         Sheet sheet = workbook.createSheet("CV_" + nom + "_" + prenom);

//         // Style pour l'en-tête
//         CellStyle headerStyle = workbook.createCellStyle();
//         Font font = workbook.createFont();
//         font.setBold(true);
//         font.setColor(IndexedColors.WHITE.getIndex());
//         headerStyle.setFont(font);
//         headerStyle.setFillForegroundColor(IndexedColors.DARK_BLUE.getIndex());
//         headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);

//         // Style pour les données
//         CellStyle dataStyle = workbook.createCellStyle();
//         dataStyle.setWrapText(true);

//         int rowNum = 0;

//         // 1. INFORMATIONS PERSONNELLES
//         Row personalHeaderRow = sheet.createRow(rowNum++);
//         Cell personalHeaderCell = personalHeaderRow.createCell(0);
//         personalHeaderCell.setCellValue("INFORMATIONS PERSONNELLES");
//         personalHeaderCell.setCellStyle(headerStyle);

//         Row personalRow1 = sheet.createRow(rowNum++);
//         personalRow1.createCell(0).setCellValue("Nom");
//         personalRow1.createCell(1).setCellValue(nom);

//         Row personalRow2 = sheet.createRow(rowNum++);
//         personalRow2.createCell(0).setCellValue("Prénom");
//         personalRow2.createCell(1).setCellValue(prenom);

//         Row personalRow3 = sheet.createRow(rowNum++);
//         personalRow3.createCell(0).setCellValue("Date de naissance");
//         personalRow3.createCell(1).setCellValue(ddn != null ? ddn.toString() : "");

//         Row personalRow4 = sheet.createRow(rowNum++);
//         personalRow4.createCell(0).setCellValue("Email");
//         personalRow4.createCell(1).setCellValue(email);

//         Row personalRow5 = sheet.createRow(rowNum++);
//         personalRow5.createCell(0).setCellValue("Téléphone");
//         personalRow5.createCell(1).setCellValue(telephone != null ? telephone : "");

//         Row personalRow6 = sheet.createRow(rowNum++);
//         personalRow6.createCell(0).setCellValue("Localisation");
//         personalRow6.createCell(1).setCellValue(localisation != null ? localisation : "");

//         rowNum++; // Ligne vide

//         // 2. DIPLÔMES
//         if (diplomes != null && !diplomes.isEmpty()) {
//             Row diplomeHeaderRow = sheet.createRow(rowNum++);
//             Cell diplomeHeaderCell = diplomeHeaderRow.createCell(0);
//             diplomeHeaderCell.setCellValue("DIPLÔMES ET FORMATIONS");
//             diplomeHeaderCell.setCellStyle(headerStyle);

//             // En-tête des diplômes
//             Row diplomeSubHeaderRow = sheet.createRow(rowNum++);
//             diplomeSubHeaderRow.createCell(0).setCellValue("Diplôme");
//             diplomeSubHeaderRow.createCell(1).setCellValue("Année d'obtention");
//             diplomeSubHeaderRow.createCell(2).setCellValue("Établissement");

//             for (int i = 0; i < diplomes.size(); i++) {
//                 Row diplomeRow = sheet.createRow(rowNum++);
                
//                 // Récupérer le nom du diplôme depuis la base (optionnel)
//                 String nomDiplome = "Diplôme " + (i + 1);
//                 if (diplomes.get(i) != null) {
//                     Optional<Diplome> diplomeOpt = diplomeRepository.findById(diplomes.get(i));
//                     if (diplomeOpt.isPresent()) {
//                         nomDiplome = diplomeOpt.get().getNiveau().getLibelle();
//                     }
//                 }
                
//                 diplomeRow.createCell(0).setCellValue(nomDiplome);
//                 diplomeRow.createCell(1).setCellValue(i < anneesDiplomes.size() ? 
//                     anneesDiplomes.get(i) != null ? anneesDiplomes.get(i).toString() : "" : "");
//                 diplomeRow.createCell(2).setCellValue(i < etablissementsDiplomes.size() ? 
//                     etablissementsDiplomes.get(i) != null ? etablissementsDiplomes.get(i) : "" : "");
//             }
//             rowNum++; // Ligne vide
//         }

//         // 3. EXPÉRIENCES PROFESSIONNELLES
//         if (poste != null && !poste.isEmpty()) {
//             Row experienceHeaderRow = sheet.createRow(rowNum++);
//             Cell experienceHeaderCell = experienceHeaderRow.createCell(0);
//             experienceHeaderCell.setCellValue("EXPÉRIENCES PROFESSIONNELLES");
//             experienceHeaderCell.setCellStyle(headerStyle);

//             // En-tête des expériences
//             Row experienceSubHeaderRow = sheet.createRow(rowNum++);
//             experienceSubHeaderRow.createCell(0).setCellValue("Poste");
//             experienceSubHeaderRow.createCell(1).setCellValue("Entreprise");
//             experienceSubHeaderRow.createCell(2).setCellValue("Date début");
//             experienceSubHeaderRow.createCell(3).setCellValue("Date fin");
//             experienceSubHeaderRow.createCell(4).setCellValue("Description");

//             for (int i = 0; i < poste.size(); i++) {
//                 Row experienceRow = sheet.createRow(rowNum++);
//                 experienceRow.createCell(0).setCellValue(i < poste.size() ? poste.get(i) != null ? poste.get(i) : "" : "");
//                 experienceRow.createCell(1).setCellValue(i < entreprise.size() ? entreprise.get(i) != null ? entreprise.get(i) : "" : "");
//                 experienceRow.createCell(2).setCellValue(i < date_debut.size() && date_debut.get(i) != null ? 
//                     date_debut.get(i).toString() : "");
//                 experienceRow.createCell(3).setCellValue(i < date_fin.size() && date_fin.get(i) != null ? 
//                     date_fin.get(i).toString() : "En cours");
//                 experienceRow.createCell(4).setCellValue(i < Description.size() ? 
//                     Description.get(i) != null ? Description.get(i) : "" : "");
//             }
//             rowNum++; // Ligne vide
//         }

//         // 4. LANGUES
//         if (langues != null && !langues.isEmpty()) {
//             Row langueHeaderRow = sheet.createRow(rowNum++);
//             Cell langueHeaderCell = langueHeaderRow.createCell(0);
//             langueHeaderCell.setCellValue("LANGUES");
//             langueHeaderCell.setCellStyle(headerStyle);

//             // En-tête des langues
//             Row langueSubHeaderRow = sheet.createRow(rowNum++);
//             langueSubHeaderRow.createCell(0).setCellValue("Langue");
//             langueSubHeaderRow.createCell(1).setCellValue("Niveau");

//             for (int i = 0; i < langues.size(); i++) {
//                 Row langueRow = sheet.createRow(rowNum++);
                
//                 // Récupérer le nom de la langue depuis la base (optionnel)
//                 String nomLangue = "Langue " + (i + 1);
//                 if (langues.get(i) != null) {
//                     Optional<Langue> langueOpt = langueRepository.findById(langues.get(i));
//                     if (langueOpt.isPresent()) {
//                         nomLangue = langueOpt.get().getNom();
//                     }
//                 }
                
//                 langueRow.createCell(0).setCellValue(nomLangue);
//                 langueRow.createCell(1).setCellValue(i < niveauxLangues.size() ? 
//                     niveauxLangues.get(i) != null ? niveauxLangues.get(i) : "" : "");
//             }
//         }

//         // Ajuster la largeur des colonnes
//         for (int i = 0; i < 5; i++) {
//             sheet.autoSizeColumn(i);
//         }

//         ByteArrayOutputStream bos = new ByteArrayOutputStream();
//         workbook.write(bos);
//         workbook.close();
//         byte[] bytes = bos.toByteArray();

//         System.out.println("=== FIN EXPORT EXCEL - SUCCÈS ===");

//         return ResponseEntity.ok()
//                 .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=CV_" + nom + "_" + prenom + ".xlsx")
//                 .contentType(MediaType.APPLICATION_OCTET_STREAM)
//                 .body(bytes);

//     } catch (Exception e) {
//         System.out.println("=== ERREUR EXPORT EXCEL ===");
//         e.printStackTrace();
//         throw e;
//     }
// }

// @PostMapping("/creer-depuis-csv")
// public String creerProfilDepuisCSV(HttpSession session, Model model, RedirectAttributes redirectAttributes) {
//     try {
//         System.out.println("=== DEBUT CREATION PROFIL DEPUIS CSV ===");
        
//         Map<String, Object> csvData = (Map<String, Object>) session.getAttribute("csvData");
//         Long id_annonce = (Long) session.getAttribute("id_annonce");
        
//         if (csvData == null) {
//             redirectAttributes.addFlashAttribute("erreur", "Aucune donnée CSV trouvée");
//             return "redirect:/annonces";
//         }

//         // Extraire les données du CSV
//         String nom = (String) csvData.get("nom");
//         String prenom = (String) csvData.get("prénom");
//         String email = (String) csvData.get("email");
//         String telephone = (String) csvData.get("téléphone");
//         String localisation = (String) csvData.get("localisation");
//         String dateNaissanceStr = (String) csvData.get("date_de_naissance");
        
//         // Convertir la date de naissance
//         LocalDate ddn = null;
//         if (dateNaissanceStr != null && !dateNaissanceStr.trim().isEmpty()) {
//             try {
//                 ddn = LocalDate.parse(dateNaissanceStr);
//             } catch (Exception e) {
//                 System.out.println("Erreur conversion date naissance: " + dateNaissanceStr);
//             }
//         }

//         // Vérifier les champs obligatoires
//         if (nom == null || prenom == null || email == null || ddn == null) {
//             redirectAttributes.addFlashAttribute("erreur", 
//                 "Données CSV incomplètes. Champs obligatoires: Nom, Prénom, Email, Date de naissance");
//             return "redirect:/annonces";
//         }

//         // Vérifier si un profil avec cet email existe déjà
//         Optional<Profil> profilExistant = profilRepository.findByEmail(email);
//         if (profilExistant.isPresent()) {
//             redirectAttributes.addFlashAttribute("erreur", "Un profil avec cet email existe déjà.");
//             return "redirect:/postuler/" + id_annonce;
//         }

//         // **CRÉATION DU PROFIL DE BASE**
//         Profil profil = new Profil();
//         profil.setDdn(ddn);
//         profil.setEmail(email);
//         profil.setLocalisation(localisation);
//         profil.setNom(nom);
//         profil.setPrenom(prenom);
//         profil.setTelephone(telephone);
//         profil.setDateCreation(LocalDateTime.now());

//         // Pas de photo ni CV depuis le CSV
//         profil.setSary(null);
//         profil.setCv(null);

//         Profil profilSauvegarde = profilRepository.save(profil);
//         System.out.println("Profil créé avec ID: " + profilSauvegarde.getId());

//         // **CRÉATION DE L'UTILISATEUR**
//         User user = new User();
//         user.setDateCreation(LocalDateTime.now());
//         user.setLogin(email);
        
//         String motDePasseGenere = generateSecurePassword();
//         user.setMdp(profilSauvegarde.getNom()); // Ou utiliser motDePasseGenere
//         user.setProfil(profilSauvegarde);

//         Optional<Role> roleCandidat = roleRepository.findRoleCandidat().stream().findFirst();
//         if (roleCandidat.isPresent()) {
//             user.setRole(roleCandidat.get());
//         } else {
//             throw new RuntimeException("Rôle candidat non trouvé");
//         }

//         User userSauvegarde = userRepository.save(user);
//         System.out.println("Utilisateur créé avec ID: " + userSauvegarde.getId());

//         // **GESTION DES DIPLÔMES DEPUIS CSV**
//         @SuppressWarnings("unchecked")
//         List<Map<String, String>> diplomesCSV = (List<Map<String, String>>) csvData.get("diplomes");
//         if (diplomesCSV != null && !diplomesCSV.isEmpty()) {
//             for (Map<String, String> diplomeData : diplomesCSV) {
//                 String nomDiplome = diplomeData.get("diplome");
//                 String anneeStr = diplomeData.get("annee");
//                 String etablissement = diplomeData.get("etablissement");
                
//                 if (nomDiplome != null && !nomDiplome.trim().isEmpty()) {
//                     // Chercher le diplôme correspondant dans la base
//                     Optional<Diplome> diplomeOpt = findMatchingDiplome(nomDiplome);
                    
//                     if (diplomeOpt.isPresent()) {
//                         ProfilDiplome profilDiplome = new ProfilDiplome();
//                         profilDiplome.setProfil(profilSauvegarde);
//                         profilDiplome.setDiplome(diplomeOpt.get());
                        
//                         // Gérer l'année d'obtention
//                         if (anneeStr != null && !anneeStr.trim().isEmpty()) {
//                             try {
//                                 profilDiplome.setAnneeObtention(Integer.parseInt(anneeStr));
//                             } catch (NumberFormatException e) {
//                                 System.out.println("Erreur conversion année diplôme: " + anneeStr);
//                             }
//                         }
                        
//                         profilDiplome.setEtablissement(etablissement != null ? etablissement : "");
//                         profilDiplomeRepository.save(profilDiplome);
//                         System.out.println("Diplôme ajouté depuis CSV: " + diplomeOpt.get().getNiveau());
//                     } else {
//                         System.out.println("Diplôme non trouvé: " + nomDiplome);
//                     }
//                 }
//             }
//         }

//         // **GESTION DES EXPÉRIENCES DEPUIS CSV**
//         @SuppressWarnings("unchecked")
//         List<Map<String, String>> experiencesCSV = (List<Map<String, String>>) csvData.get("experiences");
//         if (experiencesCSV != null && !experiencesCSV.isEmpty()) {
//             for (Map<String, String> expData : experiencesCSV) {
//                 String poste = expData.get("poste");
//                 String entreprise = expData.get("entreprise");
//                 String dateDebutStr = expData.get("date_debut");
//                 String dateFinStr = expData.get("date_fin");
//                 String description = expData.get("description");
                
//                 if (poste != null && entreprise != null && dateDebutStr != null) {
//                     try {
//                         Experience experience = new Experience();
//                         experience.setDateDebut(LocalDate.parse(dateDebutStr));
                        
//                         if (dateFinStr != null && !dateFinStr.trim().isEmpty()) {
//                             experience.setDateFin(LocalDate.parse(dateFinStr));
//                         }
                        
//                         experience.setDescription(description != null ? description : "");
//                         experience.setEntreprise(entreprise);
//                         experience.setPoste(poste);

//                         Experience experienceSauvegardee = experienceRepository.save(experience);

//                         ProfilExperience profilExperience = new ProfilExperience();
//                         profilExperience.setProfil(profilSauvegarde);
//                         profilExperience.setExperience(experienceSauvegardee);
//                         profilExperienceRepository.save(profilExperience);
//                         System.out.println("Expérience ajoutée depuis CSV: " + poste);
                        
//                     } catch (Exception e) {
//                         System.out.println("Erreur création expérience: " + e.getMessage());
//                     }
//                 }
//             }
//         }

//         // **GESTION DES LANGUES DEPUIS CSV**
//         @SuppressWarnings("unchecked")
//         List<Map<String, String>> languesCSV = (List<Map<String, String>>) csvData.get("langues");
//         if (languesCSV != null && !languesCSV.isEmpty()) {
//             for (Map<String, String> langueData : languesCSV) {
//                 String nomLangue = langueData.get("langue");
//                 String niveau = langueData.get("niveau");
                
//                 if (nomLangue != null && niveau != null) {
//                     // Chercher la langue correspondante dans la base
//                     Optional<Langue> langueOpt = findMatchingLangue(nomLangue);
                    
//                     if (langueOpt.isPresent()) {
//                         try {
//                             NiveauLangue niveauEnum = convertToNiveauLangue(niveau);
//                             ProfilLangue profilLangue = new ProfilLangue();
//                             profilLangue.setProfil(profilSauvegarde);
//                             profilLangue.setLangue(langueOpt.get());
//                             profilLangue.setNiveau(niveauEnum);
//                             profilLangueRepository.save(profilLangue);
//                             System.out.println("Langue ajoutée depuis CSV: " + langueOpt.get().getNom());
//                         } catch (IllegalArgumentException e) {
//                             System.out.println("Niveau de langue non reconnu: " + niveau);
//                         }
//                     } else {
//                         System.out.println("Langue non trouvée: " + nomLangue);
//                     }
//                 }
//             }
//         }

//         // **GESTION DE LA CANDIDATURE (SI id_annonce EST FOURNI)**
//         if (id_annonce != null) {
//             Optional<Annonce> annonceOpt = annonceRepository.findById(id_annonce);
//             if (annonceOpt.isPresent()) {
//                 Candidature candidature = new Candidature();
//                 candidature.setAnnonce(annonceOpt.get());
//                 candidature.setProfil(profilSauvegarde);
//                 candidature.setStatut(StatutCandidature.EN_ATTENTE);
//                 candidature.setDateCandidature(LocalDateTime.now());

//                 Candidature candidatureSauvegardee = candidatRepository.save(candidature);
//                 System.out.println("Candidature créée avec ID: " + candidatureSauvegardee.getId());

//                 // Classification du candidat
//                 boolean estQualifie = classifierCandidat(profilSauvegarde, annonceOpt.get());

//                 if (estQualifie) {
//                     // Candidat qualifié
//                     CandidatQualifie candidatQualifie = new CandidatQualifie();
//                     candidatQualifie.setCandidature(candidatureSauvegardee);
//                     candidatQualifie.setAnnonce(annonceOpt.get());
//                     candidatQualifie.setProfil(profilSauvegarde);
//                     candidatQualifie.setMotifQualification("Correspondance des critères principaux");
//                     candidatQualifie.setDateQualification(LocalDateTime.now());
//                     candidatQualifieRepository.save(candidatQualifie);

//                     // Préparer le QCM
//                     Long idBranche = getBrancheIdFromAnnonce(annonceOpt.get());
//                     List<QCM> qcmList = qcmRepository.findRandomByBrancheId(idBranche);

//                     model.addAttribute("qcmList", qcmList);
//                     model.addAttribute("annonce", annonceOpt.get());
//                     model.addAttribute("idCandidature", candidatureSauvegardee.getId());
//                     model.addAttribute("emailCandidat", email);
//                     model.addAttribute("motDePasse", motDePasseGenere);

//                     envoyerEmailIdentifiants(email, motDePasseGenere, annonceOpt.get().getTitre());

//                     // Nettoyer la session
//                     session.removeAttribute("csvData");
//                     session.removeAttribute("id_annonce");

//                     return "qcm";

//                 } else {
//                     // Candidat NON qualifié
//                     candidatureService.changerStatutCandidature(candidatureSauvegardee.getId(), StatutCandidature.REJETE,
//                             "Non qualification aux critères principaux", null);

//                     redirectAttributes.addFlashAttribute("message",
//                             "Votre candidature a été enregistrée mais ne correspond pas aux critères requis.");

//                     envoyerEmailIdentifiants(email, motDePasseGenere, annonceOpt.get().getTitre());

//                     // Nettoyer la session
//                     session.removeAttribute("csvData");
//                     session.removeAttribute("id_annonce");

//                     return "Annonce";
//                 }
//             }
//         } else {
//             // Cas: Création de profil sans candidature immédiate
//             envoyerEmailIdentifiants(email, motDePasseGenere, "votre compte candidat");
//             redirectAttributes.addFlashAttribute("success",
//                     "Profil créé avec succès depuis CSV! Vos identifiants ont été envoyés à " + email);
            
//             // Nettoyer la session
//             session.removeAttribute("csvData");
//             session.removeAttribute("id_annonce");
            
//             return "connexion";
//         }

//         System.out.println("=== FIN CREATION PROFIL DEPUIS CSV - SUCCES ===");
        
//         // Nettoyer la session
//         session.removeAttribute("csvData");
//         session.removeAttribute("id_annonce");
        
//         redirectAttributes.addFlashAttribute("success",
//                 "Profil créé avec succès depuis CSV! Vos identifiants ont été envoyés à " + email);
//         return "connexion";

//     } catch (Exception e) {
//         System.out.println("=== ERREUR DANS CREATION PROFIL DEPUIS CSV ===");
//         e.printStackTrace();
        
//         // Nettoyer la session en cas d'erreur
//         session.removeAttribute("csvData");
//         session.removeAttribute("id_annonce");
        
//         redirectAttributes.addFlashAttribute("erreur",
//                 "Une erreur s'est produite lors de la création du profil depuis CSV: " + e.getMessage());
//         return "creer-profil";
//     }
// }

// // Méthodes utilitaires pour le matching des données CSV
// private Optional<Diplome> findMatchingDiplome(String nomDiplome) {
//     // Implémentez la logique pour trouver le diplôme correspondant
//     // Par exemple, chercher par nom ou par branche
//     return diplomeRepository.findByBrancheNomContainingIgnoreCase(nomDiplome)
//             .stream()
//             .findFirst();
// }

// private Optional<Langue> findMatchingLangue(String nomLangue) {
//     // Chercher la langue par nom
//     return langueRepository.findByNomContainingIgnoreCase(nomLangue);
// }

// private NiveauLangue convertToNiveauLangue(String niveau) {
//     if (niveau == null) return NiveauLangue.DEBUTANT;
    
//     switch (niveau.toUpperCase()) {
//         case "DEBUTANT":
//         case "DÉBUTANT":
//             return NiveauLangue.DEBUTANT;
//         case "INTERMEDIAIRE":
//         case "INTERMÉDIAIRE":
//             return NiveauLangue.INTERMEDIAIRE;
//         case "AVANCE":
//         case "AVANCÉ":
//             return NiveauLangue.AVANCE;
//         case "BILINGUE":
//             return NiveauLangue.BILINGUE;
//         default:
//             return NiveauLangue.DEBUTANT;
//     }
// }


// }
