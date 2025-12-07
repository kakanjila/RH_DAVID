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
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "profil")
public class Profil {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nom;

    @Column(nullable = false)
    private String prenom;

    @Column(nullable = false)
    private LocalDate ddn;

    private String sary;

    @Column(nullable = false, unique = true)
    private String email;

    private String telephone;

    private String cv;

    private String localisation;

    @Column(name = "date_creation")
    private LocalDateTime dateCreation = LocalDateTime.now();

    // Constructeurs
    public Profil() {}

    public Profil(String nom, String prenom, LocalDate ddn, String email) {
        this.nom = nom;
        this.prenom = prenom;
        this.ddn = ddn;
        this.email = email;
    }

    public Profil(String cv, LocalDate ddn, String email,  String localisation, String nom, String prenom, String sary, String telephone) {
        this.cv = cv;
        this.ddn = ddn;
        this.email = email;
        this.localisation = localisation;
        this.nom = nom;
        this.prenom = prenom;
        this.sary = sary;
        this.telephone = telephone;
        this.dateCreation = LocalDateTime.now();
    }

    // Getters et Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }

    public LocalDate getDdn() { return ddn; }
    public void setDdn(LocalDate ddn) { this.ddn = ddn; }

    public String getSary() { return sary; }
    public void setSary(String sary) { this.sary = sary; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getTelephone() { return telephone; }
    public void setTelephone(String telephone) { this.telephone = telephone; }

    public String getCv() { return cv; }
    public void setCv(String cv) { this.cv = cv; }

    public String getLocalisation() { return localisation; }
    public void setLocalisation(String localisation) { this.localisation = localisation; }

    public LocalDateTime getDateCreation() { return dateCreation; }
    public void setDateCreation(LocalDateTime dateCreation) { this.dateCreation = dateCreation; }
}