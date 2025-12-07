package com.example.serving_web_content.repository;

import com.example.serving_web_content.model.Employee;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepository extends BaseRepository<Employee, Long> {
    boolean existsByEmail(String email);
    boolean existsByCinNumber(String cinNumber);
}