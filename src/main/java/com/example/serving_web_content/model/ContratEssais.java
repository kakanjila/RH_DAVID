package com.example.serving_web_content.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDate;
import java.time.LocalDateTime;
@Entity
@Table(name = "contrat_essais")
public class ContratEssais {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "id_candidature")
    private Long idCandidature;
    
    @Column(name = "id_annonce")
    private Long idAnnonce;
    
    @Column(name = "id_profil")
    private Long idProfil;
    
    @Column(name = "date_debut_essai")
    private LocalDate dateDebutEssai;
    
    @Column(name = "date_fin_essai")
    private LocalDate dateFinEssai;
    
    @Column(name = "salaire_essai")
    private Double salaireEssai;
    
    @Enumerated(EnumType.STRING)
    private StatutContrat statut;
    
    @Column(name = "date_creation")
    private LocalDateTime dateCreation;
    
    // Getters et setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getIdCandidature() {
        return idCandidature;
    }

    public void setIdCandidature(Long idCandidature) {
        this.idCandidature = idCandidature;
    }

    public Long getIdAnnonce() {
        return idAnnonce;
    }

    public void setIdAnnonce(Long idAnnonce) {
        this.idAnnonce = idAnnonce;
    }

    public Long getIdProfil() {
        return idProfil;
    }

    public void setIdProfil(Long idProfil) {
        this.idProfil = idProfil;
    }

    public LocalDate getDateDebutEssai() {
        return dateDebutEssai;
    }

    public void setDateDebutEssai(LocalDate dateDebutEssai) {
        this.dateDebutEssai = dateDebutEssai;
    }

    public LocalDate getDateFinEssai() {
        return dateFinEssai;
    }

    public void setDateFinEssai(LocalDate dateFinEssai) {
        this.dateFinEssai = dateFinEssai;
    }

    public Double getSalaireEssai() {
        return salaireEssai;
    }

    public void setSalaireEssai(Double salaireEssai) {
        this.salaireEssai = salaireEssai;
    }

    public StatutContrat getStatut() {
        return statut;
    }

    public void setStatut(StatutContrat statut) {
        this.statut = statut;
    }

    public LocalDateTime getDateCreation() {
        return dateCreation;
    }

    public void setDateCreation(LocalDateTime dateCreation) {
        this.dateCreation = dateCreation;
    }
}

