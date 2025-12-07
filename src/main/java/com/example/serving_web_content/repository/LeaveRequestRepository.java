package com.example.serving_web_content.repository;

import com.example.serving_web_content.model.Employee;
import com.example.serving_web_content.model.LeaveRequest;
import com.example.serving_web_content.model.LeaveStatus;
import com.example.serving_web_content.model.LeaveType;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface LeaveRequestRepository extends BaseRepository<LeaveRequest, Long> {
    List<LeaveRequest> findByEmployee(Employee employee);
    List<LeaveRequest> findByStatus(LeaveStatus status);

    @Query("SELECT lr FROM LeaveRequest lr WHERE lr.employee.id = :employeeId " +
           "AND ((lr.startDate BETWEEN :startDate AND :endDate) OR " +
           "(lr.endDate BETWEEN :startDate AND :endDate))")
    List<LeaveRequest> findOverlappingLeaves(
        @Param("employeeId") Long employeeId,
        @Param("startDate") LocalDate startDate,
        @Param("endDate") LocalDate endDate
    );

    @Query("SELECT COALESCE(SUM(lr.durationDays), 0) FROM LeaveRequest lr " +
           "WHERE lr.employee.id = :employeeId " +
           "AND lr.leaveType = 'PAID_LEAVE' " +
           "AND EXTRACT(YEAR FROM lr.startDate) = :year " +
           "AND lr.status = 'APPROVED'")
    int countUsedPaidLeaveDays(@Param("employeeId") Long employeeId, @Param("year") int year);

    @Query("SELECT COALESCE(SUM(lr.durationDays), 0) FROM LeaveRequest lr " +
           "WHERE lr.employee.id = :employeeId " +
           "AND lr.leaveType = :type " +
           "AND EXTRACT(YEAR FROM lr.startDate) = :year " +
           "AND lr.status = 'APPROVED'")
    int countUsedLeaveDaysByType(@Param("employeeId") Long employeeId,
                                 @Param("type") LeaveType type,
                                 @Param("year") int year);

    @Query("SELECT lr FROM LeaveRequest lr WHERE lr.employee = :employee " +
           "AND ((lr.startDate BETWEEN :startDate AND :endDate) " +
           "OR (lr.endDate BETWEEN :startDate AND :endDate) " +
           "OR (lr.startDate <= :startDate AND lr.endDate >= :endDate))")
    List<LeaveRequest> findByEmployeeAndStartDateBetweenOrEndDateBetween(
        @Param("employee") Employee employee,
        @Param("startDate") LocalDate startDate,
        @Param("endDate") LocalDate endDate
    );

    @Query("SELECT lr FROM LeaveRequest lr WHERE lr.status = :status AND lr.requestDate < :requestDate")
    List<LeaveRequest> findByStatusAndRequestDateBefore(
        @Param("status") LeaveStatus status,
        @Param("requestDate") LocalDate requestDate
    );
}