package com.example.serving_web_content.model.rh;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "contrat")
public class Contrat {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private com.example.serving_web_content.model.Profil profil;

    @Column(nullable = false)
    private String type; // CDI, CDD, stage, etc.
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private String periodeEssai;
    private boolean renouvelable;

   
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

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public LocalDate getDateDebut() {
        return dateDebut;
    }

    public void setDateDebut(LocalDate dateDebut) {
        this.dateDebut = dateDebut;
    }

    public LocalDate getDateFin() {
        return dateFin;
    }

    public void setDateFin(LocalDate dateFin) {
        this.dateFin = dateFin;
    }

    public String getPeriodeEssai() {
        return periodeEssai;
    }

    public void setPeriodeEssai(String periodeEssai) {
        this.periodeEssai = periodeEssai;
    }

    public boolean isRenouvelable() {
        return renouvelable;
    }

    public void setRenouvelable(boolean renouvelable) {
        this.renouvelable = renouvelable;
    }
}
