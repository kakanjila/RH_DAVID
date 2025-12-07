package com.example.serving_web_content.controller.rh;

import com.example.serving_web_content.model.Employee;
import com.example.serving_web_content.model.Payroll;
import com.example.serving_web_content.service.EmployeeService;
import com.example.serving_web_content.service.PayrollService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.time.YearMonth;
import java.util.List;

@RestController
@RequestMapping("/api/payrolls")
public class PayrollController {

    private final PayrollService payrollService;
    private final EmployeeService employeeService;

    @Autowired
    public PayrollController(PayrollService payrollService,
                           EmployeeService employeeService) {
        this.payrollService = payrollService;
        this.employeeService = employeeService;
    }

    @GetMapping
    public ResponseEntity<List<Payroll>> getAllPayrolls() {
        return ResponseEntity.ok(payrollService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Payroll> getPayrollById(@PathVariable Long id) {
        return payrollService.findById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Payroll> createPayroll(@RequestBody Payroll payroll) {
        // Validate employee exists
        if (payroll.getEmployee() == null || payroll.getEmployee().getId() == null) {
            return ResponseEntity.badRequest().build();
        }
        
        Employee employee = employeeService.findById(payroll.getEmployee().getId())
            .orElseThrow(() -> new RuntimeException("Employee not found"));
            
        payroll.setEmployee(employee);
        
        // Calculate totals
        payroll.calculateTotals();
        
        Payroll savedPayroll = payrollService.save(payroll);
        
        URI location = ServletUriComponentsBuilder
            .fromCurrentRequest()
            .path("/{id}")
            .buildAndExpand(savedPayroll.getId())
            .toUri();
            
        return ResponseEntity.created(location).body(savedPayroll);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Payroll> updatePayroll(
            @PathVariable Long id,
            @RequestBody Payroll payrollDetails) {
        
        if (!payrollService.exists(id)) {
            return ResponseEntity.notFound().build();
        }

        payrollDetails.setId(id);
        
        // Ensure employee is not changed
        if (payrollDetails.getEmployee() == null) {
            Payroll existing = payrollService.findById(id)
                .orElseThrow(() -> new RuntimeException("Payroll not found"));
            payrollDetails.setEmployee(existing.getEmployee());
        }
        
        // Recalculate totals
        payrollDetails.calculateTotals();
        
        Payroll updatedPayroll = payrollService.update(id, payrollDetails);
        return ResponseEntity.ok(updatedPayroll);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePayroll(@PathVariable Long id) {
        if (!payrollService.exists(id)) {
            return ResponseEntity.notFound().build();
        }
        
        payrollService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/employee/{employeeId}")
    public ResponseEntity<List<Payroll>> getPayrollsByEmployee(@PathVariable Long employeeId) {
        Employee employee = employeeService.findById(employeeId)
            .orElseThrow(() -> new RuntimeException("Employee not found"));
            
        return ResponseEntity.ok(payrollService.findByEmployee(employee));
    }

    @GetMapping("/period")
    public ResponseEntity<List<Payroll>> getPayrollsByPeriod(
            @RequestParam int year,
            @RequestParam int month) {
        
        return ResponseEntity.ok(payrollService.findByYearAndMonth(year, month));
    }

    @PostMapping("/{id}/calculate")
    public ResponseEntity<Payroll> calculatePayroll(@PathVariable Long id) {
        Payroll payroll = payrollService.findById(id)
            .orElseThrow(() -> new RuntimeException("Payroll not found"));
            
        // Recalculate totals
        payroll.calculateTotals();
        
        return ResponseEntity.ok(payrollService.save(payroll));
    }

    @PostMapping("/{id}/approve")
    public ResponseEntity<Payroll> approvePayroll(@PathVariable Long id) {
        Payroll payroll = payrollService.findById(id)
            .orElseThrow(() -> new RuntimeException("Payroll not found"));
            
        // Add approval logic here
        // payroll.setStatus(PayrollStatus.APPROVED);
        
        return ResponseEntity.ok(payrollService.save(payroll));
    }

    @PostMapping("/generate")
    public ResponseEntity<List<Payroll>> generatePayrolls(
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM") YearMonth period) {
        
        // Implementation for batch payroll generation
        // This would typically involve:
        // 1. Getting all active employees
        // 2. Creating/updating payroll records for the period
        // 3. Calculating earnings and deductions
        // 4. Saving all records
        
        return ResponseEntity.ok().build();
    }

    @GetMapping(value = "/export", produces = "text/csv")
    public ResponseEntity<String> exportMonthlyPayrolls(
            @RequestParam int year,
            @RequestParam int month) {

        List<Payroll> payrolls = payrollService.findByYearAndMonth(year, month);

        StringBuilder sb = new StringBuilder();
        sb.append("employeeId;employeeName;period;baseSalary;grossSalary;totalDeductions;netSalary;cnaps;ostie;irsa;otherDeductions\n");

        for (Payroll p : payrolls) {
            String employeeName = "";
            if (p.getEmployee() != null) {
                employeeName = (p.getEmployee().getFirstName() != null ? p.getEmployee().getFirstName() : "")
                        + " "
                        + (p.getEmployee().getLastName() != null ? p.getEmployee().getLastName() : "");
            }

            sb.append(p.getEmployee() != null ? p.getEmployee().getId() : "")
              .append(";")
              .append(employeeName.trim())
              .append(";")
              .append(p.getPeriod() != null ? p.getPeriod().toString() : "")
              .append(";")
              .append(p.getBaseSalary())
              .append(";")
              .append(p.getGrossSalary())
              .append(";")
              .append(p.getTotalDeductions())
              .append(";")
              .append(p.getNetSalary())
              .append(";")
              .append(p.getCnaps())
              .append(";")
              .append(p.getOstie())
              .append(";")
              .append(p.getIrsa())
              .append(";")
              .append(p.getOtherDeductions())
              .append("\n");
        }
        
        String filename = String.format("payrolls-%d-%02d.csv", year, month);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + filename)
                .body(sb.toString());
    }

    @GetMapping(value = "/export/employee", produces = "text/csv")
    public ResponseEntity<String> exportEmployeePayroll(
            @RequestParam Long employeeId,
            @RequestParam int year,
            @RequestParam int month) {

        List<Payroll> payrolls = payrollService.findByYearAndMonth(year, month);

        // Filtrer pour l'employé demandé
        payrolls = payrolls.stream()
                .filter(p -> p.getEmployee() != null && employeeId.equals(p.getEmployee().getId()))
                .toList();

        StringBuilder sb = new StringBuilder();
        sb.append("employeeId;employeeName;period;baseSalary;grossSalary;totalDeductions;netSalary;cnaps;ostie;irsa;otherDeductions\n");

        for (Payroll p : payrolls) {
            String employeeName = "";
            if (p.getEmployee() != null) {
                employeeName = (p.getEmployee().getFirstName() != null ? p.getEmployee().getFirstName() : "")
                        + " "
                        + (p.getEmployee().getLastName() != null ? p.getEmployee().getLastName() : "");
            }

            sb.append(p.getEmployee() != null ? p.getEmployee().getId() : "")
              .append(";")
              .append(employeeName.trim())
              .append(";")
              .append(p.getPeriod() != null ? p.getPeriod().toString() : "")
              .append(";")
              .append(p.getBaseSalary())
              .append(";")
              .append(p.getGrossSalary())
              .append(";")
              .append(p.getTotalDeductions())
              .append(";")
              .append(p.getNetSalary())
              .append(";")
              .append(p.getCnaps())
              .append(";")
              .append(p.getOstie())
              .append(";")
              .append(p.getIrsa())
              .append(";")
              .append(p.getOtherDeductions())
              .append("\n");
        }

        return ResponseEntity.ok(sb.toString());
    }
}