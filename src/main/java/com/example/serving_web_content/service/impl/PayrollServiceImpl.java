package com.example.serving_web_content.service.impl;

import com.example.serving_web_content.model.Employee;
import com.example.serving_web_content.model.Payroll;
import com.example.serving_web_content.model.PayrollConfig;
import com.example.serving_web_content.model.PayrollStatus;
import com.example.serving_web_content.repository.PayrollConfigRepository;
import com.example.serving_web_content.repository.PayrollRepository;

import com.example.serving_web_content.service.PayrollService;

import jakarta.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.YearMonth;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class PayrollServiceImpl implements PayrollService {

    private final PayrollRepository payrollRepository;
    private final PayrollConfigRepository payrollConfigRepository;

    @Autowired
    public PayrollServiceImpl(PayrollRepository payrollRepository,
                              PayrollConfigRepository payrollConfigRepository) {
        this.payrollRepository = payrollRepository;
        this.payrollConfigRepository = payrollConfigRepository;
    }

    @Override
    public List<Payroll> findAll() {
        return payrollRepository.findAll();
    }

    @Override
    public Page<Payroll> findAll(Pageable pageable) {
        return payrollRepository.findAll(pageable);
    }

    @Override
    public Optional<Payroll> findById(Long id) {
        return payrollRepository.findById(id);
    }

    @Override
    public Payroll save(Payroll payroll) {
        applyAutomaticContributions(payroll);
        payroll.calculateTotals();
        return payrollRepository.save(payroll);
    }

    @Override
    public Payroll update(Long id, Payroll payrollDetails) {
        return payrollRepository.findById(id)
            .map(payroll -> {
                // Update all fields from payrollDetails to payroll
                payroll.setEmployee(payrollDetails.getEmployee());
                payroll.setPeriod(payrollDetails.getPeriod());
                payroll.setBaseSalary(payrollDetails.getBaseSalary());
                payroll.setOvertimePay(payrollDetails.getOvertimePay());
                payroll.setBonus(payrollDetails.getBonus());
                payroll.setCommissions(payrollDetails.getCommissions());
                payroll.setOtherEarnings(payrollDetails.getOtherEarnings());
                payroll.setCnaps(payrollDetails.getCnaps());
                payroll.setOstie(payrollDetails.getOstie());
                payroll.setIrsa(payrollDetails.getIrsa());
                payroll.setSocialSecurity(payrollDetails.getSocialSecurity());
                payroll.setOtherDeductions(payrollDetails.getOtherDeductions());
                payroll.setPaidLeaveDays(payrollDetails.getPaidLeaveDays());
                payroll.setUnpaidLeaveDays(payrollDetails.getUnpaidLeaveDays());
                payroll.setLeaveDeduction(payrollDetails.getLeaveDeduction());
                // Recalcule les contributions et totaux
                applyAutomaticContributions(payroll);
                payroll.calculateTotals();
                payroll.setStatus(payrollDetails.getStatus());
                payroll.setNotes(payrollDetails.getNotes());
                payroll.setPayslipUrl(payrollDetails.getPayslipUrl());
                return payrollRepository.save(payroll);
            })
            .orElseThrow(() -> new RuntimeException("Payroll not found with id: " + id));
    }

    private void applyAutomaticContributions(Payroll payroll) {
        PayrollConfig config = payrollConfigRepository.findAll().stream()
            .findFirst()
            .orElse(null);

        if (config == null) {
            return; // aucun paramétrage, ne rien changer
        }

        double base = payroll.getBaseSalary();

        if (payroll.getCnaps() == 0.0) {
            payroll.setCnaps(base * (config.getCnapsRate() / 100.0));
        }
        if (payroll.getOstie() == 0.0) {
            payroll.setOstie(base * (config.getOstieRate() / 100.0));
        }
        if (payroll.getIrsa() == 0.0) {
            payroll.setIrsa(base * (config.getIrsaRate() / 100.0));
        }
    }

    @Override
    public void delete(Long id) {
        payrollRepository.deleteById(id);
    }

    @Override
    public boolean exists(Long id) {
        return payrollRepository.existsById(id);
    }

    @Override
    public List<Payroll> findByEmployee(Employee employee) {
        return payrollRepository.findByEmployee(employee);
    }

    @Override
    public List<Payroll> findByYearAndMonth(int year, int month) {
        // Convert year and month to YearMonth
        YearMonth yearMonth = YearMonth.of(year, month);
        // Find payrolls for the given period
        return payrollRepository.findByPeriod(yearMonth);
    }
}