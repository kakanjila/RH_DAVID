package com.example.serving_web_content.model.rh;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "document_rh")
public class DocumentRH {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private com.example.serving_web_content.model.Profil profil;

    @Column(nullable = false)
    private String type; // CIN, diplôme, attestation, etc.
    private String cheminFichier;
    private LocalDate dateAjout;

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

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getCheminFichier() {
        return cheminFichier;
    }

    public void setCheminFichier(String cheminFichier) {
        this.cheminFichier = cheminFichier;
    }

    public LocalDate getDateAjout() {
        return dateAjout;
    }

    public void setDateAjout(LocalDate dateAjout) {
        this.dateAjout = dateAjout;
    }
}
