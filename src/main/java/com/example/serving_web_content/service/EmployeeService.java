package com.example.serving_web_content.service;

import com.example.serving_web_content.model.Employee;
import com.example.serving_web_content.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class EmployeeService implements BaseService<Employee, Long> {

    private final EmployeeRepository employeeRepository;

    @Autowired
    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Override
    public List<Employee> findAll() {
        return employeeRepository.findAll();
    }

    @Override
    public Page<Employee> findAll(Pageable pageable) {
        return employeeRepository.findAll(pageable);
    }

    @Override
    public Optional<Employee> findById(Long id) {
        return employeeRepository.findById(id);
    }

    @Override
    public Employee save(Employee employee) {
        if (employee.getId() != null) {
            // Update existing employee
            return employeeRepository.save(employee);
        }
        // Add any business logic before saving new employee
        return employeeRepository.save(employee);
    }

    @Override
    public Employee update(Long id, Employee employeeDetails) {
        return employeeRepository.findById(id)
            .map(employee -> {
                employee.setFirstName(employeeDetails.getFirstName());
                employee.setLastName(employeeDetails.getLastName());
                // Update other fields as needed
                return employeeRepository.save(employee);
            })
            .orElseThrow(() -> new RuntimeException("Employee not found with id " + id));
    }

    @Override
    public void delete(Long id) {
        employeeRepository.deleteById(id);
    }

    @Override
    public boolean exists(Long id) {
        return employeeRepository.existsById(id);
    }

    public boolean emailExists(String email) {
        return employeeRepository.existsByEmail(email);
    }

    public boolean cinNumberExists(String cinNumber) {
        return employeeRepository.existsByCinNumber(cinNumber);
    }
}