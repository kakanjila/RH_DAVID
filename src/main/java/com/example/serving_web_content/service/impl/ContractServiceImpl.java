package com.example.serving_web_content.service.impl;

import com.example.serving_web_content.model.Contract;
import com.example.serving_web_content.model.Employee;
import com.example.serving_web_content.repository.ContractRepository;
import com.example.serving_web_content.service.ContractService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class ContractServiceImpl implements ContractService {

    private final ContractRepository contractRepository;

    @Autowired
    public ContractServiceImpl(ContractRepository contractRepository) {
        this.contractRepository = contractRepository;
    }

    @Override
    public List<Contract> findAll() {
        return contractRepository.findAll();
    }

    @Override
    public Optional<Contract> findById(Long id) {
        return contractRepository.findById(id);
    }

    @Override
    public Contract save(Contract contract) {
        return contractRepository.save(contract);
    }

    @Override
    public Contract update(Long id, Contract contract) {
        contract.setId(id);
        return contractRepository.save(contract);
    }

    @Override
    public void delete(Long id) {
        contractRepository.deleteById(id);
    }

    @Override
    public boolean exists(Long id) {
        return contractRepository.existsById(id);
    }

    @Override
    public List<Contract> findByEmployeeId(Long employeeId) {
        return contractRepository.findByEmployeeId(employeeId);
    }
    
    @Override
    public List<Contract> findByEmployee(Employee employee) {
        return contractRepository.findByEmployee(employee);
    }
    
    @Override
    public List<Contract> findActiveContracts() {
        return contractRepository.findActiveContracts();
    }
    
    @Override
    public List<Contract> findExpiringContracts(LocalDate startDate, LocalDate endDate) {
        return contractRepository.findExpiringContracts(startDate, endDate);
    }
}
