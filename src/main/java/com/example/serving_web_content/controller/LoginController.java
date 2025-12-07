package com.example.serving_web_content.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.serving_web_content.repository.DiplomeRepository;
import com.example.serving_web_content.repository.ExperienceRepository;
import com.example.serving_web_content.repository.LangueRepository;
import com.example.serving_web_content.repository.ProfilDiplomeRepository;
import com.example.serving_web_content.repository.ProfilExperienceRepository;
import com.example.serving_web_content.repository.ProfilLangueRepository;
import com.example.serving_web_content.repository.AnnonceRepository;
import com.example.serving_web_content.repository.EntretienRepository;
import com.example.serving_web_content.repository.CandidatRepository;
import com.example.serving_web_content.repository.*;
import com.example.serving_web_content.model.*;

import jakarta.servlet.http.HttpSession;

@Controller
public class LoginController {

    @Autowired
    private ProfilRepository profilRepository;

    @Autowired
    private DiplomeRepository diplomeRepository;

    @Autowired
    private ExperienceRepository experienceRepository;

    @Autowired
    private LangueRepository langueRepository;

    @Autowired
    private ProfilDiplomeRepository profilDiplomeRepository;

    @Autowired
    private ProfilExperienceRepository profilExperienceRepository;

    @Autowired
    private ProfilLangueRepository profilLangueRepository;

    @Autowired
    private AnnonceRepository annonceRepository;

    @Autowired
    private CandidatRepository candidatRepository;

    @Autowired
    private QCMRepository qcmRepository;

    @Autowired
    private TestQCMRepository testQCMRepository;

    @Autowired
    private TestQCMReponseRepository testQCMReponseRepository;

    @Autowired
    private CandidatQualifieRepository candidatQualifieRepository;

    @Autowired
    private EntretienRepository entretienRepository;

    @Autowired
    private UserRepository userRepository;

    @GetMapping("/login_form")
    public String loginForm(Model model) {
        return "login";
    }

    @GetMapping("/login")
    public String loginSubmit(
            @RequestParam String username,
            @RequestParam String password,
            Model model,
            RedirectAttributes redirectAttributes,
            HttpSession session) {

        try {
            System.out.println("=== DÉBUT TENTATIVE DE CONNEXION ===");
            System.out.println("Username reçu: '" + username + "'");
            System.out.println("Password reçu: '" + password + "'");
            System.out.println("Longueur password: " + password.length());

            // Recherche de l'utilisateur
            List<User> users = userRepository.findByLogin(username);
            System.out.println("Nombre d'utilisateurs trouvés: " + users.size());

            if (users.size() > 1) {
                System.out.println("⚠️  Attention: plusieurs utilisateurs avec le même login!");
                for (int i = 0; i < users.size(); i++) {
                    User u = users.get(i);
                    System.out.println("Utilisateur " + i + ": " + u.getLogin() + " (ID: " + u.getId() + ")");
                }
            }

            // Vérification si l'utilisateur existe
            if (users.isEmpty()) {
                System.out.println("❌ Aucun utilisateur trouvé avec ce login");
                model.addAttribute("error", "Nom d'utilisateur ou mot de passe incorrect");
                return "login";
            }

            User user = users.get(0);
            System.out.println("Utilisateur trouvé - ID: " + user.getId());
            System.out.println("Login: '" + user.getLogin() + "'");
            System.out.println("Mot de passe en base: '" + user.getMdp() + "'");
            System.out.println("Longueur mdp en base: " + user.getMdp().length());
            System.out.println("Mot de passe saisi: '" + password + "'");
            System.out.println("Longueur mdp saisi: " + password.length());

            // Comparaison détaillée des mots de passe
            boolean passwordMatch = user.getMdp().equals(password);
            System.out.println("Les mots de passe correspondent: " + passwordMatch);

            if (!passwordMatch) {
                // Vérification des caractères invisibles
                System.out.println("🔍 Analyse détaillée du mot de passe:");
                char[] dbChars = user.getMdp().toCharArray();
                char[] inputChars = password.toCharArray();

                System.out.println("Caractères en base:");
                for (int i = 0; i < dbChars.length; i++) {
                    System.out.println("  [" + i + "]: '" + dbChars[i] + "' (code: " + (int) dbChars[i] + ")");
                }

                System.out.println("Caractères saisis:");
                for (int i = 0; i < inputChars.length; i++) {
                    System.out.println("  [" + i + "]: '" + inputChars[i] + "' (code: " + (int) inputChars[i] + ")");
                }

                System.out.println("❌ Mot de passe incorrect");
                model.addAttribute("error", "Nom d'utilisateur ou mot de passe incorrect");
                return "login";
            }

            // Vérification du rôle
            Role role = user.getRole();
            if (role == null) {
                System.out.println("❌ L'utilisateur n'a pas de rôle défini");
                model.addAttribute("error", "Problème de configuration du compte");
                return "login";
            }

            System.out.println("Rôle ID: " + role.getId());
            System.out.println("Rôle nom: '" + role.getNom() + "'");
            System.out.println("Est administrateur: " + "Administrateur".equals(role.getNom()));

            if (!"Administrateur".equals(role.getNom())) {
                System.out.println("❌ L'utilisateur n'est pas administrateur");
                model.addAttribute("error", "Accès réservé aux administrateurs");
                return "login";
            }

            // Authentification réussie
            System.out.println("✅ Connexion réussie - Utilisateur administrateur");
            session.setAttribute("adminUser", user);
            System.out.println("Session attribute set: adminUser");
            System.out.println("=== FIN TENTATIVE DE CONNEXION ===");
            return "Acceuil_admin";

        } catch (Exception e) {
            System.out.println("❌ Exception lors de l'authentification: " + e.getMessage());
            e.printStackTrace();
            model.addAttribute("error", "Erreur technique lors de l'authentification");
            return "login";
        }
    }
    // @GetMapping("/Acceuil_Candidat")
    // public String Acceuil_Candidat(Model model){
    // return "Acceuil_Candidat";
    // }

    // @GetMapping("/test")
    // public String test(Model model) {
    // return "test";
    // }

    // @GetMapping("/annonce")
    // public String annonce(Model model) {
    // return "Annonce";
    // }

    // @GetMapping("/postulation")
    // public String postulation(Model model) {
    // return "Postulation";
    // }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login_form";
    }
}
