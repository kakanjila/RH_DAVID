package com.example.serving_web_content.model;

import lombok.Data;
import jakarta.persistence.*;
import java.time.LocalDate;

@Data
@Entity
@Table(name = "contracts")
public class Contract {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "employee_id", nullable = false)
    private Employee employee;
    
    @Enumerated(EnumType.STRING)
    private ContractType contractType;
    
    private LocalDate startDate;
    private LocalDate endDate;
    private Integer trialPeriodDays;
    private Double baseSalary;
    private String position;
    private String department;
    private String contractFileUrl;
    private String notes;
    
    @Enumerated(EnumType.STRING)
    private ContractStatus status = ContractStatus.ACTIVE;
    
    private LocalDate createdAt = LocalDate.now();
    private LocalDate updatedAt = LocalDate.now();
}

enum ContractType {
    CDI,        // Contrat à durée indéterminée
    CDD,        // Contrat à durée déterminée
    STAGE,      // Stage
    APPRENTI,   // Contrat d'apprentissage
    INTERIM     // Intérim
}

