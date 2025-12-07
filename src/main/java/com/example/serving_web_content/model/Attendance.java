package com.example.serving_web_content.model;

import lombok.Data;
import jakarta.persistence.*;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Duration;

@Data
@Entity
@Table(name = "attendances")
public class Attendance {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "employee_id", nullable = false)
    private Employee employee;
    
    private LocalDate attendanceDate;
    private LocalDateTime timeIn;
    private LocalDateTime timeOut;
    
    @Transient
    public Long getWorkingMinutes() {
        if (timeIn != null && timeOut != null) {
            return Duration.between(timeIn, timeOut).toMinutes();
        }
        return 0L;
    }
    
    @Transient
    public Double getWorkingHours() {
        Long minutes = getWorkingMinutes();
        return minutes > 0 ? Math.round((minutes / 60.0) * 100.0) / 100.0 : 0.0;
    }
    
    private boolean isPresent = true;
    private boolean isLate = false;
    private boolean leftEarly = false;
    private boolean isOvertime = false;
    private String notes;
    
    @Enumerated(EnumType.STRING)
    private AttendanceStatus status = AttendanceStatus.PRESENT;
    
    private LocalDateTime createdAt = LocalDateTime.now();
    private LocalDateTime updatedAt = LocalDateTime.now();
    
    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}


