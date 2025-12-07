package com.example.serving_web_content.model;

public enum NiveauLangue {
    DEBUTANT("Debutant"),
    INTERMEDIAIRE("Intermediaire"),
    AVANCE("Avance"),
    BILINGUE("Bilingue");

    private final String libelle;
    NiveauLangue(String libelle) { this.libelle = libelle; }
    public String getLibelle() { return libelle; }

    // public boolean estSuperieurOuEqual(NiveauLangue autre) {
    //     return this.ordre >= autre.ordre;
    // }    
}
