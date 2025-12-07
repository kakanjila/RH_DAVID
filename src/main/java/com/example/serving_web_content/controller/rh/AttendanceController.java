package com.example.serving_web_content.controller.rh;

import com.example.serving_web_content.model.Attendance;
import com.example.serving_web_content.model.AttendanceStatus;
import com.example.serving_web_content.model.Employee;
import com.example.serving_web_content.service.AttendanceMonthlyReport;
import com.example.serving_web_content.service.AttendanceService;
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
@RequestMapping("/api/attendances")
public class AttendanceController {

    private final AttendanceService attendanceService;
    private final EmployeeService employeeService;

    @Autowired
    public AttendanceController(AttendanceService attendanceService,
                              EmployeeService employeeService) {
        this.attendanceService = attendanceService;
        this.employeeService = employeeService;
    }

    @GetMapping
    public ResponseEntity<List<Attendance>> getAllAttendances() {
        return ResponseEntity.ok(attendanceService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Attendance> getAttendanceById(@PathVariable Long id) {
        return attendanceService.findById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Attendance> createAttendance(@RequestBody Attendance attendance) {
        // Validate employee exists
        if (attendance.getEmployee() == null || attendance.getEmployee().getId() == null) {
            return ResponseEntity.badRequest().build();
        }
        
        Employee employee = employeeService.findById(attendance.getEmployee().getId())
            .orElseThrow(() -> new RuntimeException("Employee not found"));
            
        attendance.setEmployee(employee);
        
        Attendance savedAttendance = attendanceService.save(attendance);
        
        URI location = ServletUriComponentsBuilder
            .fromCurrentRequest()
            .path("/{id}")
            .buildAndExpand(savedAttendance.getId())
            .toUri();
            
        return ResponseEntity.created(location).body(savedAttendance);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Attendance> updateAttendance(
            @PathVariable Long id,
            @RequestBody Attendance attendanceDetails) {
        
        if (!attendanceService.exists(id)) {
            return ResponseEntity.notFound().build();
        }

        attendanceDetails.setId(id);
        
        // Ensure employee is not changed
        if (attendanceDetails.getEmployee() == null) {
            Attendance existing = attendanceService.findById(id)
                .orElseThrow(() -> new RuntimeException("Attendance not found"));
            attendanceDetails.setEmployee(existing.getEmployee());
        }
        
        Attendance updatedAttendance = attendanceService.update(id, attendanceDetails);
        return ResponseEntity.ok(updatedAttendance);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAttendance(@PathVariable Long id) {
        if (!attendanceService.exists(id)) {
            return ResponseEntity.notFound().build();
        }
        
        attendanceService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/employee/{employeeId}")
    public ResponseEntity<List<Attendance>> getAttendancesByEmployeeAndDateRange(
            @PathVariable Long employeeId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        
        Employee employee = employeeService.findById(employeeId)
            .orElseThrow(() -> new RuntimeException("Employee not found"));
            
        return ResponseEntity.ok(attendanceService
            .findByEmployeeAndAttendanceDateBetween(employee, startDate, endDate));
    }

    @GetMapping("/monthly")
    public ResponseEntity<List<Attendance>> getMonthlyAttendances(
            @RequestParam Long employeeId,
            @RequestParam int year,
            @RequestParam int month) {
        
        Employee employee = employeeService.findById(employeeId)
            .orElseThrow(() -> new RuntimeException("Employee not found"));
            
        return ResponseEntity.ok(attendanceService
            .findByEmployeeAndMonth(employeeId, year, month));
    }

    @GetMapping("/report/monthly")
    public ResponseEntity<AttendanceMonthlyReport> getMonthlyReport(
            @RequestParam Long employeeId,
            @RequestParam int year,
            @RequestParam int month) {

        // Vérifie que l'employé existe (cohérent avec les autres endpoints)
        employeeService.findById(employeeId)
            .orElseThrow(() -> new RuntimeException("Employee not found"));

        AttendanceMonthlyReport report = attendanceService.getMonthlyReport(employeeId, year, month);
        return ResponseEntity.ok(report);
    }

    @PostMapping("/check-in")
    public ResponseEntity<Attendance> checkIn(@RequestParam Long employeeId) {
        Employee employee = employeeService.findById(employeeId)
            .orElseThrow(() -> new RuntimeException("Employee not found"));
            
        Attendance attendance = new Attendance();
        attendance.setEmployee(employee);
        attendance.setAttendanceDate(LocalDate.now());
        attendance.setTimeIn(java.time.LocalDateTime.now());
        attendance.setStatus(AttendanceStatus.PRESENT);
        
        return ResponseEntity.ok(attendanceService.save(attendance));
    }

    @PostMapping("/check-out/{attendanceId}")
    public ResponseEntity<Attendance> checkOut(@PathVariable Long attendanceId) {
        Attendance attendance = attendanceService.findById(attendanceId)
            .orElseThrow(() -> new RuntimeException("Attendance record not found"));
            
        attendance.setTimeOut(java.time.LocalDateTime.now());
        
        // Calculate if late or left early
        // Add your business logic here
        
        return ResponseEntity.ok(attendanceService.save(attendance));
    }
}