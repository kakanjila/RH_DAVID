package com.example.serving_web_content.model.rh;

import jakarta.persistence.*;

@Entity
@Table(name = "categorie_personnel")
public class CategoriePersonnel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String nom;

    // Exemples: Ouvrier, Employé, TAM, Cadre, Dirigeant
    private String description;

    // ...getters/setters...
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
