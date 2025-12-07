package com.example.serving_web_content.service;

import com.example.serving_web_content.model.Diplome;
import com.example.serving_web_content.repository.DiplomeRepository;
import com.example.serving_web_content.repository.CandidatRepository;
import com.example.serving_web_content.repository.HistoriqueCandidatureRepository;
import com.example.serving_web_content.model.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
// import org.springframework.stereotype.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import jakarta.transaction.Transactional;


@Service
@Transactional
public class CandidatureService {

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
}