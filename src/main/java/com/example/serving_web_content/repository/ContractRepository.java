package com.example.serving_web_content.repository;

import com.example.serving_web_content.model.Contract;
import com.example.serving_web_content.model.ContractStatus;
import com.example.serving_web_content.model.Employee;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ContractRepository extends BaseRepository<Contract, Long> {
    List<Contract> findByEmployee(Employee employee);
    List<Contract> findByStatus(ContractStatus status);
    
    @Query("SELECT c FROM Contract c WHERE c.employee.id = :employeeId " +
           "AND c.status = 'ACTIVE' " +
           "AND (c.endDate IS NULL OR c.endDate >= CURRENT_DATE)")
    List<Contract> findByEmployeeId(@Param("employeeId") Long employeeId);
    
    @Query("SELECT c FROM Contract c WHERE c.status = 'ACTIVE' " +
           "AND (c.endDate IS NULL OR c.endDate >= CURRENT_DATE)")
    List<Contract> findActiveContracts();
    
    @Query("SELECT c FROM Contract c WHERE c.endDate BETWEEN :startDate AND :endDate")
    List<Contract> findExpiringContracts(
        @Param("startDate") LocalDate startDate,
        @Param("endDate") LocalDate endDate
    );
}