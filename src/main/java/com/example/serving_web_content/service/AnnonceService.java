package com.example.serving_web_content.service;

import com.example.serving_web_content.model.Annonce;
import com.example.serving_web_content.model.Diplome;
import com.example.serving_web_content.model.*;
import com.example.serving_web_content.repository.AnnonceRepository;
import com.example.serving_web_content.repository.CandidatRepository;
import com.example.serving_web_content.repository.HistoriqueCandidatureRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import com.example.serving_web_content.model.Candidature;

@Service
public class AnnonceService {

    @Autowired
    private AnnonceRepository annonceRepository;

    @Autowired
    private CandidatRepository candidatureRepository;

    @Autowired
    private HistoriqueCandidatureRepository historiqueCandidatureRepository;





    public void changerStatutCandidature(Long candidatureId, StatutCandidature nouveauStatut, 
                                       String motif, User utilisateur) {
        // 1. Récupérer la candidature actuelle
        Candidature candidature = candidatureRepository.findById(candidatureId)
            .orElseThrow(() -> new RuntimeException("Candidature non trouvée"));
        
        // 2. Sauvegarder l'historique AVANT de changer
        HistoriqueCandidature historique = new HistoriqueCandidature();
        historique.setCandidature(candidature);
        historique.setAncienStatut(candidature.getStatut().name());
        historique.setNouveauStatut(nouveauStatut.name());
        historique.setDateChangement(LocalDateTime.now());
        historique.setMotifChangement(motif);
        historique.setUtilisateur(utilisateur);
        
        historiqueCandidatureRepository.save(historique);
        
        // 3. Mettre à jour le statut actuel
        candidature.setStatut(nouveauStatut);
        candidatureRepository.save(candidature);
    }

    /**
     * Récupère toutes les annonces actives triées par date
     */
    

    /**
     * Récupère les annonces avec filtres
     */
   public List<Annonce> searchAnnonces(String keyword, Long brancheId, String localisation) {
        System.out.println("Searching with keyword: " + keyword + ", branche: " + brancheId + ", localisation: " + localisation);
        
        // Implémentation de base - à adapter selon votre repository
        if (keyword == null && brancheId == null && localisation == null) {
            List<Annonce> all = annonceRepository.findAll();
            System.out.println("Found " + all.size() + " annonces without filters");
            return all;
        }
        
        // Ajoutez votre logique de filtrage ici
        return annonceRepository.findAll(); // temporaire
    }

    /**
     * Récupère une annonce par son ID
     */
    public Annonce getAnnonceById(Long id) {
        return annonceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Annonce non trouvée avec l'id: " + id));
    }

    /**
     * Compte le nombre d'annonces actives
     */
    public long countAnnoncesActives() {
        return annonceRepository.countByRecruteTrueAndDateFinAfter(LocalDateTime.now());
    }

    /**
     * Récupère les annonces par branche
     */
    public List<Annonce> getAnnoncesByBranche(Long brancheId) {
        return annonceRepository.findByBrancheIdAndRecruteTrueOrderByDatePublicationDesc(brancheId);
    }

    /**
     * Récupère les annonces par localisation
     */
    public List<Annonce> getAnnoncesByLocalisation(String localisation) {
        return annonceRepository.findByLocalisationContainingIgnoreCaseAndRecruteTrueOrderByDatePublicationDesc(localisation);
    }

    // Dans AnnonceService.java
public List<Annonce> getAllAnnonces() {
    return annonceRepository.findAll(); // Retourne toutes les annonces sans filtre
}

public List<Annonce> getAllAnnoncesActives() {
    return annonceRepository.findByRecruteTrue(); // Seulement les annonces actives
}

public Diplome getAll() {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'getAll'");
}

  public Annonce createAnnonce(Annonce annonce) {
        annonce.setDatePublication(LocalDateTime.now());
        return annonceRepository.save(annonce);
    }
    
    public Annonce updateAnnonce(Long id, Annonce annonceDetails) {
       Optional<Annonce> annonce = annonceRepository.findById(id);
        
        annonce.get().setTitre(annonceDetails.getTitre());
        annonce.get().setDescription(annonceDetails.getDescription());
        annonce.get().setBranche(annonceDetails.getBranche());
        annonce.get().setLocalisation(annonceDetails.getLocalisation());
        annonce.get().setRecrute(annonceDetails.isRecrute());
        annonce.get().setDateFin(annonceDetails.getDateFin());
        annonce.get().setDiplomeRequis(annonceDetails.getDiplomeRequis());
        annonce.get().setAnneesExperienceRequises(annonceDetails.getAnneesExperienceRequises());
        annonce.get().setLangueRequise(annonceDetails.getLangueRequise());
        annonce.get().setNiveauLangueMinimum(annonceDetails.getNiveauLangueMinimum());
        
        return annonceRepository.save(annonce.get());
    }
    
    public void deleteAnnonce(Long id) {
        Optional<Annonce> annonce = annonceRepository.findById(id);
              
        
        annonceRepository.delete(annonce.get());
    }

}