package com.example.serving_web_content.model;

import lombok.Data;
import jakarta.persistence.*;
import java.time.YearMonth;
import java.util.List;

@Data
@Entity
@Table(name = "payrolls")
public class Payroll {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "employee_id", nullable = false)
    private Employee employee;
    
    private YearMonth period;  // e.g., 2023-12
    private double baseSalary;
    
    // Earnings
    private double overtimePay;
    private double bonus;
    private double commissions;
    private double otherEarnings;
    
    // Deductions
    private double cnaps;          // CNAPS contribution
    private double ostie;          // OSTIE health insurance
    private double irsa;           // Income tax
    private double socialSecurity; // Other social security
    private double otherDeductions;
    
    // Leave calculations
    private int paidLeaveDays;
    private int unpaidLeaveDays;
    private double leaveDeduction;
    
    // Totals
    private double grossSalary;
    private double totalDeductions;
    private double netSalary;
    
    @Enumerated(EnumType.STRING)
    private PayrollStatus status = PayrollStatus.DRAFT;
    
    private String notes;
    private String payslipUrl;
    
    @OneToMany(mappedBy = "payroll", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PayrollItem> items;
    
    // Helper method to calculate totals
    public void calculateTotals() {
        double totalEarnings = baseSalary + overtimePay + bonus + commissions + otherEarnings;
        double totalDeductionsValue = cnaps + ostie + irsa + socialSecurity + otherDeductions + leaveDeduction;
        
        this.grossSalary = totalEarnings;
        this.totalDeductions = totalDeductionsValue;
        this.netSalary = grossSalary - totalDeductions;
    }
}


@Entity
@Table(name = "payroll_items")
@Data
class PayrollItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "payroll_id", nullable = false)
    private Payroll payroll;
    
    private String description;
    private double amount;
    
    @Enumerated(EnumType.STRING)
    private PayrollItemType type;
    
    private boolean isRecurring = false;
    private String notes;
}

enum PayrollItemType {
    EARNING,        // Revenu (primes, heures supplémentaires, etc.)
    DEDUCTION,      // Retenue (impôts, cotisations, etc.)
    TAX,            // Impôt
    CONTRIBUTION,   // Cotisation sociale
    ADVANCE,        // Avance sur salaire
    LOAN,           // Prêt employé
    OTHER           // Autre
}
