package com.example.serving_web_content.model.rh;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "presence")
public class Presence {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private com.example.serving_web_content.model.Profil profil;

    private LocalDateTime dateHeure;
    private String type; // pointage, retard, pause, etc.

    private boolean estEnRetard;
    private boolean estEnPause;
    private boolean estHeureSup;
    private int dureeMinutes;
    private String commentaire;

    // ...getters/setters...
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public com.example.serving_web_content.model.Profil getProfil() {
        return profil;
    }

    public void setProfil(com.example.serving_web_content.model.Profil profil) {
        this.profil = profil;
    }

    public LocalDateTime getDateHeure() {
        return dateHeure;
    }

    public void setDateHeure(LocalDateTime dateHeure) {
        this.dateHeure = dateHeure;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public boolean isEstEnRetard() {
        return estEnRetard;
    }

    public void setEstEnRetard(boolean estEnRetard) {
        this.estEnRetard = estEnRetard;
    }

    public boolean isEstEnPause() {
        return estEnPause;
    }

    public void setEstEnPause(boolean estEnPause) {
        this.estEnPause = estEnPause;
    }

    public boolean isEstHeureSup() {
        return estHeureSup;
    }

    public void setEstHeureSup(boolean estHeureSup) {
        this.estHeureSup = estHeureSup;
    }

    public int getDureeMinutes() {
        return dureeMinutes;
    }

    public void setDureeMinutes(int dureeMinutes) {
        this.dureeMinutes = dureeMinutes;
    }

    public String getCommentaire() {
        return commentaire;
    }

    public void setCommentaire(String commentaire) {
        this.commentaire = commentaire;
    }
}
