package com.example.serving_web_content.model;

public enum StatutEntretien {
    FAIBLE("faible"),
    MOYEN("moyen"),
    ELEVE("élevé");

    private final String libelle;
    StatutEntretien(String libelle) { this.libelle = libelle; }
    public String getLibelle() { return libelle; }
}