package com.example.serving_web_content.service;

import com.example.serving_web_content.model.Attendance;
import com.example.serving_web_content.model.Employee;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface AttendanceService {
    List<Attendance> findAll();
    Page<Attendance> findAll(Pageable pageable);
    Optional<Attendance> findById(Long id);
    Attendance save(Attendance attendance);
    Attendance update(Long id, Attendance attendanceDetails);
    void delete(Long id);
    boolean exists(Long id);
    
    List<Attendance> findByEmployeeAndDateRange(Employee employee, LocalDate startDate, LocalDate endDate);
    
    List<Attendance> findByEmployeeAndMonth(Employee employee, int year, int month);
    
    List<Attendance> findByEmployeeAndAttendanceDateBetween(Employee employee, LocalDate startDate, LocalDate endDate);
    
    List<Attendance> findByEmployeeAndMonth(Long employeeId, int year, int month);

    AttendanceMonthlyReport getMonthlyReport(Long employeeId, int year, int month);
}