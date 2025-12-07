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
@Table(name = "annonce")
public class Annonce {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String titre;

    @Column(columnDefinition = "TEXT", nullable = false)
    private String description;

    @ManyToOne
    @JoinColumn(name = "id_branche")
    private Branche branche;

    private String localisation;

    private boolean recrute = false;

    @Column(name = "date_publication")
    private LocalDateTime datePublication = LocalDateTime.now();

    @Column(name = "date_fin")
    private LocalDateTime dateFin;

    @ManyToOne
    @JoinColumn(name = "id_diplome_requis")
    private Diplome diplomeRequis;

    @Column(name = "annees_experience_requises")
    private Integer anneesExperienceRequises = 0;

    @ManyToOne
    @JoinColumn(name = "id_langue_requise")
    private Langue langueRequise;

    @Enumerated(EnumType.STRING)
    @Column(name = "niveau_langue_minimum")
    private NiveauLangue niveauLangueMinimum;

    // Constructeurs
    public Annonce() {}

    public Annonce(String titre, String description, Branche branche) {
        this.titre = titre;
        this.description = description;
        this.branche = branche;
    }

    // Getters et Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitre() { return titre; }
    public void setTitre(String titre) { this.titre = titre; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Branche getBranche() { return branche; }
    public void setBranche(Branche branche) { this.branche = branche; }

    public String getLocalisation() { return localisation; }
    public void setLocalisation(String localisation) { this.localisation = localisation; }

    public boolean isRecrute() { return recrute; }
    public void setRecrute(boolean recrute) { this.recrute = recrute; }

    public LocalDateTime getDatePublication() { return datePublication; }
    public void setDatePublication(LocalDateTime datePublication) { this.datePublication = datePublication; }

    public LocalDateTime getDateFin() { return dateFin; }
    public void setDateFin(LocalDateTime dateFin) { this.dateFin = dateFin; }

    public Diplome getDiplomeRequis() { return diplomeRequis; }
    public void setDiplomeRequis(Diplome diplomeRequis) { this.diplomeRequis = diplomeRequis; }

    public Integer getAnneesExperienceRequises() { return anneesExperienceRequises; }
    public void setAnneesExperienceRequises(Integer anneesExperienceRequises) { this.anneesExperienceRequises = anneesExperienceRequises; }

    public Langue getLangueRequise() { return langueRequise; }
    public void setLangueRequise(Langue langueRequise) { this.langueRequise = langueRequise; }

    public NiveauLangue getNiveauLangueMinimum() { return niveauLangueMinimum; }
    public void setNiveauLangueMinimum(NiveauLangue niveauLangueMinimum) { this.niveauLangueMinimum = niveauLangueMinimum; }
}