package com.example.serving_web_content.controller.rh;

import com.example.serving_web_content.model.Employee;
import com.example.serving_web_content.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    @Autowired
    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping
    public ResponseEntity<List<Employee>> getAllEmployees(Pageable pageable) {
        Page<Employee> page = employeeService.findAll(pageable);
        return ResponseEntity.ok(page.getContent());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable Long id) {
        return employeeService.findById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Employee> createEmployee(@RequestBody Employee employee) {
        if (employeeService.emailExists(employee.getEmail())) {
            return ResponseEntity.badRequest().build();
        }
        
        if (employeeService.cinNumberExists(employee.getCinNumber())) {
            return ResponseEntity.badRequest().build();
        }

        Employee savedEmployee = employeeService.save(employee);
        
        URI location = ServletUriComponentsBuilder
            .fromCurrentRequest()
            .path("/{id}")
            .buildAndExpand(savedEmployee.getId())
            .toUri();
            
        return ResponseEntity.created(location).body(savedEmployee);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Employee> updateEmployee(
            @PathVariable Long id,
            @RequestBody Employee employeeDetails) {
        
        if (!employeeService.exists(id)) {
            return ResponseEntity.notFound().build();
        }

        employeeDetails.setId(id);
        Employee updatedEmployee = employeeService.update(id, employeeDetails);
        return ResponseEntity.ok(updatedEmployee);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployee(@PathVariable Long id) {
        if (!employeeService.exists(id)) {
            return ResponseEntity.notFound().build();
        }
        
        employeeService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search")
    public ResponseEntity<List<Employee>> searchEmployees(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String department,
            Pageable pageable) {
        
        // Implementation for search would go here
        // For now, return all employees
        Page<Employee> page = employeeService.findAll(pageable);
        return ResponseEntity.ok(page.getContent());
    }
}