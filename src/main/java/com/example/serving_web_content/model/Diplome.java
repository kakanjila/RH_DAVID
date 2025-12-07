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


@Entity
@Table(name = "diplome")
public class Diplome {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "id_branche", nullable = false)
    private Branche branche;

    @Column(name = "ordre_niveau", nullable = false)
    private Integer ordreNiveau;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private NiveauDiplome niveau;

    // Constructeurs
    public Diplome() {}

    public Diplome(Branche branche, Integer ordreNiveau, NiveauDiplome niveau) {
        this.branche = branche;
        this.ordreNiveau = ordreNiveau;
        this.niveau = niveau;
    }

    // Getters et Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Branche getBranche() { return branche; }
    public void setBranche(Branche branche) { this.branche = branche; }

    public Integer getOrdreNiveau() { return ordreNiveau; }
    public void setOrdreNiveau(Integer ordreNiveau) { this.ordreNiveau = ordreNiveau; }

    public NiveauDiplome getNiveau() { return niveau; }
    public void setNiveau(NiveauDiplome niveau) { this.niveau = niveau; }
}