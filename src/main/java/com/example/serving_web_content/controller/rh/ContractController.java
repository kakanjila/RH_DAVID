package com.example.serving_web_content.controller.rh;

import com.example.serving_web_content.model.Contract;
import com.example.serving_web_content.model.Employee;
import com.example.serving_web_content.service.ContractService;
import com.example.serving_web_content.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/contracts")
public class ContractController {

    private final ContractService contractService;
    private final EmployeeService employeeService;

    @Autowired
    public ContractController(ContractService contractService, 
                            EmployeeService employeeService) {
        this.contractService = contractService;
        this.employeeService = employeeService;
    }

    @GetMapping
    public ResponseEntity<List<Contract>> getAllContracts() {
        return ResponseEntity.ok(contractService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Contract> getContractById(@PathVariable Long id) {
        return contractService.findById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Contract> createContract(@RequestBody Contract contract) {
        // Validate employee exists
        if (contract.getEmployee() == null || contract.getEmployee().getId() == null) {
            return ResponseEntity.badRequest().build();
        }
        
        Employee employee = employeeService.findById(contract.getEmployee().getId())
            .orElseThrow(() -> new RuntimeException("Employee not found"));
            
        contract.setEmployee(employee);
        
        Contract savedContract = contractService.save(contract);
        
        URI location = ServletUriComponentsBuilder
            .fromCurrentRequest()
            .path("/{id}")
            .buildAndExpand(savedContract.getId())
            .toUri();
            
        return ResponseEntity.created(location).body(savedContract);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Contract> updateContract(
            @PathVariable Long id,
            @RequestBody Contract contractDetails) {
        
        if (!contractService.exists(id)) {
            return ResponseEntity.notFound().build();
        }

        contractDetails.setId(id);
        
        // Ensure employee is not changed
        if (contractDetails.getEmployee() == null) {
            Contract existing = contractService.findById(id)
                .orElseThrow(() -> new RuntimeException("Contract not found"));
            contractDetails.setEmployee(existing.getEmployee());
        }
        
        Contract updatedContract = contractService.update(id, contractDetails);
        return ResponseEntity.ok(updatedContract);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteContract(@PathVariable Long id) {
        if (!contractService.exists(id)) {
            return ResponseEntity.notFound().build();
        }
        
        contractService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/employee/{employeeId}")
    public ResponseEntity<List<Contract>> getContractsByEmployee(@PathVariable Long employeeId) {
        Employee employee = employeeService.findById(employeeId)
            .orElseThrow(() -> new RuntimeException("Employee not found"));
            
        return ResponseEntity.ok(contractService.findByEmployee(employee));
    }

    @GetMapping("/active")
    public ResponseEntity<List<Contract>> getActiveContracts() {
        return ResponseEntity.ok(contractService.findActiveContracts());
    }

    @GetMapping("/expiring")
    public ResponseEntity<List<Contract>> getExpiringContracts(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        
        return ResponseEntity.ok(contractService.findExpiringContracts(startDate, endDate));
    }
}