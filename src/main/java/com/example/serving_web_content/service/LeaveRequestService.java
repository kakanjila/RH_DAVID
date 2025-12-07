package com.example.serving_web_content.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.serving_web_content.exception.ResourceNotFoundException;
import com.example.serving_web_content.model.Employee;
import com.example.serving_web_content.model.LeaveRequest;
import com.example.serving_web_content.model.LeaveStatus;
import com.example.serving_web_content.model.LeaveType;
import com.example.serving_web_content.repository.EmployeeRepository;
import com.example.serving_web_content.repository.LeaveRequestRepository;

import java.time.LocalDate;
import java.time.Year;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class LeaveRequestService implements BaseService<LeaveRequest, Long> {

    private static final double PAID_LEAVE_DAYS_PER_MONTH = 2.5;
    private static final int MAX_LEAVE_DAYS = 30; // 2.5 * 12 months

    private final LeaveRequestRepository leaveRequestRepository;
    private final EmployeeRepository employeeRepository;

    @Autowired
    public LeaveRequestService(LeaveRequestRepository leaveRequestRepository, 
                             EmployeeRepository employeeRepository) {
        this.leaveRequestRepository = leaveRequestRepository;
        this.employeeRepository = employeeRepository;
    }

    @Override
    public List<LeaveRequest> findAll() {
        return leaveRequestRepository.findAll();
    }

    @Override
    public Page<LeaveRequest> findAll(Pageable pageable) {
        return leaveRequestRepository.findAll(pageable);
    }

    @Override
    public Optional<LeaveRequest> findById(Long id) {
        return leaveRequestRepository.findById(id);
    }

    @Override
    public LeaveRequest save(LeaveRequest leaveRequest) {
        // Validate leave request
        validateLeaveRequest(leaveRequest);
        return leaveRequestRepository.save(leaveRequest);
    }

    @Override
    public LeaveRequest update(Long id, LeaveRequest leaveRequestDetails) {
        return leaveRequestRepository.findById(id)
            .map(leaveRequest -> {
                leaveRequest.setLeaveType(leaveRequestDetails.getLeaveType());
                leaveRequest.setStartDate(leaveRequestDetails.getStartDate());
                leaveRequest.setEndDate(leaveRequestDetails.getEndDate());
                leaveRequest.setReason(leaveRequestDetails.getReason());
                leaveRequest.setStatus(leaveRequestDetails.getStatus());
                leaveRequest.setComment(leaveRequestDetails.getComment());
                return leaveRequestRepository.save(leaveRequest);
            })
            .orElseThrow(() -> new RuntimeException("Leave request not found with id " + id));
    }

    @Override
    public void delete(Long id) {
        leaveRequestRepository.deleteById(id);
    }

    @Override
    public boolean exists(Long id) {
        return leaveRequestRepository.existsById(id);
    }

    public List<LeaveRequest> findByEmployee(Employee employee) {
        return leaveRequestRepository.findByEmployee(employee);
    }

    public List<LeaveRequest> findByStatus(LeaveStatus status) {
        return leaveRequestRepository.findByStatus(status);
    }

    public LeaveRequest approveLeave(Long id, Employee approvedBy) {
        return leaveRequestRepository.findById(id)
            .map(leaveRequest -> {
                if (leaveRequest.getStatus() != LeaveStatus.PENDING) {
                    throw new IllegalStateException("Only pending leave requests can be approved. Current status: " + 
                        leaveRequest.getStatus());
                }
                
                // Vérifier les conflits de dates
                List<LeaveRequest> overlappingLeaves = leaveRequestRepository
                    .findOverlappingLeaves(
                        leaveRequest.getEmployee().getId(),
                        leaveRequest.getStartDate(),
                        leaveRequest.getEndDate()
                    ).stream()
                    .filter(lr -> !lr.getId().equals(leaveRequest.getId()))
                    .collect(Collectors.toList());
                
                if (!overlappingLeaves.isEmpty()) {
                    throw new IllegalStateException("Cannot approve leave request due to overlapping with other approved leaves");
                }
                
                leaveRequest.setStatus(LeaveStatus.APPROVED);
                leaveRequest.setApprovedBy(approvedBy);
                leaveRequest.setDecisionDate(LocalDate.now());
                
                return leaveRequestRepository.save(leaveRequest);
            })
            .orElseThrow(() -> new ResourceNotFoundException("Leave request not found with id " + id));
    }

    public LeaveRequest rejectLeave(Long id, String comment, Employee rejectedBy) {
        return leaveRequestRepository.findById(id)
            .map(leaveRequest -> {
                if (leaveRequest.getStatus() != LeaveStatus.PENDING) {
                    throw new IllegalStateException("Only pending leave requests can be rejected");
                }
                leaveRequest.setStatus(LeaveStatus.REJECTED);
                leaveRequest.setApprovedBy(rejectedBy);
                leaveRequest.setComment(comment);
                leaveRequest.setDecisionDate(LocalDate.now());
                return leaveRequestRepository.save(leaveRequest);
            })
            .orElseThrow(() -> new RuntimeException("Leave request not found with id " + id));
    }

    private void validateLeaveRequest(LeaveRequest leaveRequest) {
        if (leaveRequest.getStartDate() == null || leaveRequest.getEndDate() == null) {
            throw new IllegalArgumentException("Start date and end date are required");
        }

        if (leaveRequest.getStartDate().isAfter(leaveRequest.getEndDate())) {
            throw new IllegalArgumentException("Start date must be before or equal to end date");
        }

        if (leaveRequest.getEmployee() == null || leaveRequest.getEmployee().getId() == null) {
            throw new IllegalArgumentException("Employee is required");
        }

        Employee employee = employeeRepository.findById(leaveRequest.getEmployee().getId())
            .orElseThrow(() -> new ResourceNotFoundException("Employee not found with id: " + 
                leaveRequest.getEmployee().getId()));

        // Vérifier les chevauchements
        List<LeaveRequest> overlappingLeaves = leaveRequestRepository.findOverlappingLeaves(
            employee.getId(),
            leaveRequest.getStartDate(),
            leaveRequest.getEndDate()
        );

        if (!overlappingLeaves.isEmpty()) {
            throw new IllegalStateException("There is an overlapping leave request");
        }

        // Calculer la durée
        long days = ChronoUnit.DAYS.between(leaveRequest.getStartDate(), leaveRequest.getEndDate()) + 1;
        leaveRequest.setDurationDays((int) days);

        // Vérifier le solde des congés payés si nécessaire
        if (leaveRequest.getLeaveType() == LeaveType.PAID_LEAVE) {
            validatePaidLeaveBalance(employee, leaveRequest);
        }
    }

    private void validatePaidLeaveBalance(Employee employee, LeaveRequest leaveRequest) {
        int currentYear = Year.now().getValue();
        int usedDays = leaveRequestRepository.countUsedPaidLeaveDays(
            employee.getId(), 
            currentYear
        );
        
        double availableDays = calculateAvailableLeaveDays(employee, currentYear);
        
        if (leaveRequest.getDurationDays() > (availableDays - usedDays)) {
            throw new IllegalStateException(String.format(
                "Insufficient paid leave balance. Available: %.1f days, Requested: %d days",
                (availableDays - usedDays), leaveRequest.getDurationDays()
            ));
        }
    }

    private double calculateAvailableLeaveDays(Employee employee, int year) {
        // Calculate based on hire date
        LocalDate hireDate = employee.getHireDate();
        LocalDate startOfYear = LocalDate.of(year, 1, 1);
        LocalDate endOfYear = LocalDate.of(year, 12, 31);

        // If hired in the current year
        if (hireDate.getYear() == year) {
            long monthsWorked = ChronoUnit.MONTHS.between(
                hireDate.withDayOfMonth(1), 
                endOfYear.plusMonths(1).withDayOfMonth(1)
            );
            return PAID_LEAVE_DAYS_PER_MONTH * monthsWorked;
        }
        
        // For full year
        return MAX_LEAVE_DAYS;
    }

    public List<LeaveRequest> findByEmployeeAndDateRange(Employee employee, LocalDate startDate, LocalDate endDate) {
        return leaveRequestRepository.findByEmployeeAndStartDateBetweenOrEndDateBetween(
            employee, startDate, endDate);
    }

    public static class LeaveBalance {
        private LeaveType leaveType;
        private int usedDays;
        private Double allowedDays;
        private Double remainingDays;

        public LeaveType getLeaveType() {
            return leaveType;
        }

        public void setLeaveType(LeaveType leaveType) {
            this.leaveType = leaveType;
        }

        public int getUsedDays() {
            return usedDays;
        }

        public void setUsedDays(int usedDays) {
            this.usedDays = usedDays;
        }

        public Double getAllowedDays() {
            return allowedDays;
        }

        public void setAllowedDays(Double allowedDays) {
            this.allowedDays = allowedDays;
        }

        public Double getRemainingDays() {
            return remainingDays;
        }

        public void setRemainingDays(Double remainingDays) {
            this.remainingDays = remainingDays;
        }
    }

    public List<LeaveBalance> getLeaveBalances(Employee employee, int year) {
        List<LeaveBalance> balances = new ArrayList<>();

        int usedPaid = leaveRequestRepository.countUsedPaidLeaveDays(employee.getId(), year);
        double allowedPaid = calculateAvailableLeaveDays(employee, year);
        LeaveBalance paidBalance = new LeaveBalance();
        paidBalance.setLeaveType(LeaveType.PAID_LEAVE);
        paidBalance.setUsedDays(usedPaid);
        paidBalance.setAllowedDays(allowedPaid);
        paidBalance.setRemainingDays(allowedPaid - usedPaid);
        balances.add(paidBalance);

        for (LeaveType type : EnumSet.allOf(LeaveType.class)) {
            if (type == LeaveType.PAID_LEAVE) {
                continue;
            }
            int used = leaveRequestRepository.countUsedLeaveDaysByType(employee.getId(), type, year);
            LeaveBalance balance = new LeaveBalance();
            balance.setLeaveType(type);
            balance.setUsedDays(used);
            balance.setAllowedDays(null);
            balance.setRemainingDays(null);
            balances.add(balance);
        }

        return balances;
    }

    public List<LeaveRequest> findPendingOlderThan(int days) {
        LocalDate limitDate = LocalDate.now().minusDays(days);
        return leaveRequestRepository.findByStatusAndRequestDateBefore(LeaveStatus.PENDING, limitDate);
    }
}