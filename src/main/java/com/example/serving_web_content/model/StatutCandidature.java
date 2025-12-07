package com.example.serving_web_content.model;

public enum StatutCandidature {
    EN_ATTENTE("en attente"),
    EN_REVUE("en revue"),
    ENTRETIEN("entretien"),
    REJETE("rejeté"),
    ACCEPTE("accepté");

    private final String libelle;
    StatutCandidature(String libelle) { this.libelle = libelle; }
    public String getLibelle() { return libelle; }
}