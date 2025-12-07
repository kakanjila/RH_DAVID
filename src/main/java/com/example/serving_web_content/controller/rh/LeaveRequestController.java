package com.example.serving_web_content.controller.rh;

import com.example.serving_web_content.exception.ResourceNotFoundException;
import com.example.serving_web_content.model.Employee;
import com.example.serving_web_content.model.LeaveRequest;
import com.example.serving_web_content.model.LeaveStatus;
import com.example.serving_web_content.service.EmployeeService;
import com.example.serving_web_content.service.LeaveRequestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/leave-requests")
public class LeaveRequestController {

    private final LeaveRequestService leaveRequestService;
    private final EmployeeService employeeService;

    @Autowired
    public LeaveRequestController(LeaveRequestService leaveRequestService,
                                 EmployeeService employeeService) {
        this.leaveRequestService = leaveRequestService;
        this.employeeService = employeeService;
    }

    @GetMapping
    public ResponseEntity<List<LeaveRequest>> getAllLeaveRequests() {
        return ResponseEntity.ok(leaveRequestService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<LeaveRequest> getLeaveRequestById(@PathVariable Long id) {
        return leaveRequestService.findById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<LeaveRequest> createLeaveRequest(@RequestBody LeaveRequest leaveRequest) {
        // Set default status to PENDING if not set
        if (leaveRequest.getStatus() == null) {
            leaveRequest.setStatus(LeaveStatus.PENDING);
        }

        LeaveRequest savedRequest = leaveRequestService.save(leaveRequest);
        
        URI location = ServletUriComponentsBuilder
            .fromCurrentRequest()
            .path("/{id}")
            .buildAndExpand(savedRequest.getId())
            .toUri();
            
        return ResponseEntity.created(location).body(savedRequest);
    }

    @PutMapping("/{id}")
    public ResponseEntity<LeaveRequest> updateLeaveRequest(
            @PathVariable Long id,
            @RequestBody LeaveRequest leaveRequestDetails) {
        
        if (!leaveRequestService.exists(id)) {
            return ResponseEntity.notFound().build();
        }

        leaveRequestDetails.setId(id);
        LeaveRequest updatedRequest = leaveRequestService.update(id, leaveRequestDetails);
        return ResponseEntity.ok(updatedRequest);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLeaveRequest(@PathVariable Long id) {
        if (!leaveRequestService.exists(id)) {
            return ResponseEntity.notFound().build();
        }
        
        leaveRequestService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{id}/approve")
    public ResponseEntity<LeaveRequest> approveLeaveRequest(
            @PathVariable Long id,
            @RequestParam Long approvedById) {
        
        Employee approvedBy = employeeService.findById(approvedById)
            .orElseThrow(() -> new RuntimeException("Approver not found"));
            
        return ResponseEntity.ok(leaveRequestService.approveLeave(id, approvedBy));
    }

    @PostMapping("/{id}/reject")
    public ResponseEntity<LeaveRequest> rejectLeaveRequest(
            @PathVariable Long id,
            @RequestParam Long rejectedById,
            @RequestParam String comment) {
        
        Employee rejectedBy = employeeService.findById(rejectedById)
            .orElseThrow(() -> new RuntimeException("Rejector not found"));
            
        return ResponseEntity.ok(leaveRequestService.rejectLeave(id, comment, rejectedBy));
    }

    // Mise à jour de la méthode getLeaveRequestsByEmployee pour gérer la plage de dates
@GetMapping("/employee/{employeeId}")
public ResponseEntity<List<LeaveRequest>> getLeaveRequestsByEmployee(
        @PathVariable Long employeeId,
        @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
        @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
    
    Employee employee = employeeService.findById(employeeId)
        .orElseThrow(() -> new RuntimeException("Employee not found"));
    
    List<LeaveRequest> leaveRequests;
    
    if (startDate != null && endDate != null) {
        // Si une plage de dates est fournie, filtrer par cette plage
        leaveRequests = leaveRequestService.findByEmployeeAndDateRange(employee, startDate, endDate);
    } else {
        // Sinon, retourner toutes les demandes de congé de l'employé
        leaveRequests = leaveRequestService.findByEmployee(employee);
    }
    
    return ResponseEntity.ok(leaveRequests);
}

    @GetMapping("/status/{status}")
    public ResponseEntity<List<LeaveRequest>> getLeaveRequestsByStatus(
            @PathVariable LeaveStatus status) {
        
        return ResponseEntity.ok(leaveRequestService.findByStatus(status));
    }

    @GetMapping("/employee/{employeeId}/balances")
    public ResponseEntity<List<LeaveRequestService.LeaveBalance>> getLeaveBalances(
            @PathVariable Long employeeId,
            @RequestParam(required = false) Integer year) {

        Employee employee = employeeService.findById(employeeId)
            .orElseThrow(() -> new RuntimeException("Employee not found"));

        int targetYear = (year != null) ? year : LocalDate.now().getYear();
        List<LeaveRequestService.LeaveBalance> balances =
            leaveRequestService.getLeaveBalances(employee, targetYear);

        return ResponseEntity.ok(balances);
    }

    @GetMapping("/alerts/pending")
    public ResponseEntity<List<LeaveRequest>> getPendingAlerts(
            @RequestParam(defaultValue = "7") int days) {

        List<LeaveRequest> pending = leaveRequestService.findPendingOlderThan(days);
        return ResponseEntity.ok(pending);
    }

    @ExceptionHandler(ResourceNotFoundException.class)
public ResponseEntity<?> handleResourceNotFoundException(ResourceNotFoundException ex) {
    Map<String, String> response = new HashMap<>();
    response.put("message", ex.getMessage());
    return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
}

@ExceptionHandler({IllegalArgumentException.class, IllegalStateException.class})
public ResponseEntity<?> handleBadRequestExceptions(RuntimeException ex) {
    Map<String, String> response = new HashMap<>();
    response.put("message", ex.getMessage());
    return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
}
}