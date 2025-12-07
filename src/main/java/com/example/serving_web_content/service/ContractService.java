package com.example.serving_web_content.service;

import com.example.serving_web_content.model.Contract;
import com.example.serving_web_content.model.Employee;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ContractService {
    List<Contract> findAll();
    Optional<Contract> findById(Long id);
    Contract save(Contract contract);
    Contract update(Long id, Contract contract);
    void delete(Long id);
    boolean exists(Long id);
    List<Contract> findByEmployeeId(Long employeeId);
    List<Contract> findByEmployee(Employee employee);
    List<Contract> findActiveContracts();
    List<Contract> findExpiringContracts(LocalDate startDate, LocalDate endDate);
}
