package com.example.serving_web_content.repository;

import com.example.serving_web_content.model.Attendance;
import com.example.serving_web_content.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface AttendanceRepository extends JpaRepository<Attendance, Long> {
    List<Attendance> findByEmployeeAndAttendanceDateBetween(
        Employee employee, 
        LocalDate startDate, 
        LocalDate endDate
    );
    
    @Query("SELECT a FROM Attendance a WHERE " +
           "a.employee.id = :employeeId " +
           "AND EXTRACT(YEAR FROM a.attendanceDate) = :year " +
           "AND EXTRACT(MONTH FROM a.attendanceDate) = :month")
    List<Attendance> findByEmployeeAndMonth(
        @Param("employeeId") Long employeeId,
        @Param("year") int year,
        @Param("month") int month
    );
    
    boolean existsByEmployeeAndAttendanceDate(Employee employee, LocalDate date);

    @Query("SELECT a FROM Attendance a WHERE " +
       "a.employee.id = :employeeId " +
       "AND a.attendanceDate BETWEEN :startDate AND :endDate")
List<Attendance> findByEmployeeIdAndAttendanceDateBetween(
    @Param("employeeId") Long employeeId,
    @Param("startDate") LocalDate startDate,
    @Param("endDate") LocalDate endDate
);
}