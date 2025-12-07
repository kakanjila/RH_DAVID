package com.example.serving_web_content.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.time.LocalDateTime;

@Entity
@Table(name = "entretien")
public class Entretien {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "id_candidature")
    private Candidature candidature;

    @Column(name = "datetime_debut", nullable = false)
    private LocalDateTime datetimeDebut;

    @Column(name = "datetime_fin", nullable = false)
    private LocalDateTime datetimeFin;

    private String lieu;

    @Column(columnDefinition = "TEXT")
    private String notes;

    @Enumerated(EnumType.STRING)
    private StatutEntretien statut;

    // Getters et Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Candidature getCandidature() { return candidature; }
    public void setCandidature(Candidature candidature) { this.candidature = candidature; }

    public LocalDateTime getDatetimeDebut() { return datetimeDebut; }
    public void setDatetimeDebut(LocalDateTime datetimeDebut) { this.datetimeDebut = datetimeDebut; }

    public LocalDateTime getDatetimeFin() { return datetimeFin; }
    public void setDatetimeFin(LocalDateTime datetimeFin) { this.datetimeFin = datetimeFin; }

    public String getLieu() { return lieu; }
    public void setLieu(String lieu) { this.lieu = lieu; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }

    public StatutEntretien getStatut() { return statut; }
    public void setStatut(StatutEntretien statut) { this.statut = statut; }
}