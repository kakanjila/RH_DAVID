package com.example.serving_web_content.model.rh;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "paie")
public class Paie {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private com.example.serving_web_content.model.Profil profil;

    private LocalDate datePaie;
    private double salaireBrut;
    private double retenues;
    private double netAPayer;
    private double primes;
    private double avances;
    private double heuresSupp;
    private double absences;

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

    public LocalDate getDatePaie() {
        return datePaie;
    }

    public void setDatePaie(LocalDate datePaie) {
        this.datePaie = datePaie;
    }

    public double getSalaireBrut() {
        return salaireBrut;
    }

    public void setSalaireBrut(double salaireBrut) {
        this.salaireBrut = salaireBrut;
    }

    public double getRetenues() {
        return retenues;
    }

    public void setRetenues(double retenues) {
        this.retenues = retenues;
    }

    public double getNetAPayer() {
        return netAPayer;
    }

    public void setNetAPayer(double netAPayer) {
        this.netAPayer = netAPayer;
    }

    public double getPrimes() {
        return primes;
    }

    public void setPrimes(double primes) {
        this.primes = primes;
    }

    public double getAvances() {
        return avances;
    }

    public void setAvances(double avances) {
        this.avances = avances;
    }

    public double getHeuresSupp() {
        return heuresSupp;
    }

    public void setHeuresSupp(double heuresSupp) {
        this.heuresSupp = heuresSupp;
    }

    public double getAbsences() {
        return absences;
    }

    public void setAbsences(double absences) {
        this.absences = absences;
    }
}
