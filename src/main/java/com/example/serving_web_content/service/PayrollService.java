package com.example.serving_web_content.service;

import com.example.serving_web_content.model.Employee;
import com.example.serving_web_content.model.Payroll;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface PayrollService {
    List<Payroll> findAll();
    Page<Payroll> findAll(Pageable pageable);
    Optional<Payroll> findById(Long id);
    Payroll save(Payroll payroll);
    Payroll update(Long id, Payroll payrollDetails);
    void delete(Long id);
    boolean exists(Long id);
    List<Payroll> findByEmployee(Employee employee);
    List<Payroll>findByYearAndMonth(int year, int month);
}
