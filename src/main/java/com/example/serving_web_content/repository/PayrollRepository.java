package com.example.serving_web_content.repository;

import com.example.serving_web_content.model.Employee;
import com.example.serving_web_content.model.Payroll;
import com.example.serving_web_content.model.PayrollStatus;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.YearMonth;
import java.util.List;
import java.util.Optional;

@Repository
public interface PayrollRepository extends JpaRepository<Payroll, Long> {
    List<Payroll> findByEmployee(Employee employee);
    List<Payroll> findByStatus(PayrollStatus status);
    List<Payroll> findByPeriod(YearMonth period);
}