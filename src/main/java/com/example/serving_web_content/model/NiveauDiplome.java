package com.example.serving_web_content.model;

public enum NiveauDiplome {
    BAC("Bac"), BAC_2("Bac_2"), BAC_3("Bac_3"), BAC_4("Bac_4"), 
    BAC_5("Bac_5"), BAC_6("Bac_6"), BAC_7("Bac_7"), BAC_8("Bac_8"), 
    BAC_9("Bac_9"), BAC_10("Bac_10"), DOCTORAT("Doctorat"), PROFESSORAT("Professorat");

    private final String libelle;
    NiveauDiplome(String libelle) { this.libelle = libelle; }
    public String getLibelle() { return libelle; }
}
