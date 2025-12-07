package com.example.serving_web_content.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.time.LocalDateTime;

@Entity
@Table(name = "candidat_qualifie")
public class CandidatQualifie {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "id_candidature")
    private Candidature candidature;
    
    @ManyToOne
    @JoinColumn(name = "id_annonce")
    private Annonce annonce;
    
    @ManyToOne
    @JoinColumn(name = "id_profil")
    private Profil profil;
    
    private LocalDateTime dateQualification;
    
    private String motifQualification;
    
    // Getters et setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Candidature getCandidature() {
        return candidature;
    }

    public void setCandidature(Candidature candidature) {
        this.candidature = candidature;
    }

    public Annonce getAnnonce() {
        return annonce;
    }

    public void setAnnonce(Annonce annonce) {
        this.annonce = annonce;
    }

    public Profil getProfil() {
        return profil;
    }

    public void setProfil(Profil profil) {
        this.profil = profil;
    }

    public LocalDateTime getDateQualification() {
        return dateQualification;
    }

    public void setDateQualification(LocalDateTime dateQualification) {
        this.dateQualification = dateQualification;
    }

    public String getMotifQualification() {
        return motifQualification;
    }

    public void setMotifQualification(String motifQualification) {
        this.motifQualification = motifQualification;
    }
}