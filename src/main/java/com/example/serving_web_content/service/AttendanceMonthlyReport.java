package com.example.serving_web_content.service;

public class AttendanceMonthlyReport {
    private Long employeeId;
    private int year;
    private int month;
    private int totalDaysRecorded;
    private int totalDaysPresent;
    private long totalWorkingMinutes;
    private double totalWorkingHours;
    private int lateDays;
    private int overtimeDays;

    public Long getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public int getMonth() {
        return month;
    }

    public void setMonth(int month) {
        this.month = month;
    }

    public int getTotalDaysRecorded() {
        return totalDaysRecorded;
    }

    public void setTotalDaysRecorded(int totalDaysRecorded) {
        this.totalDaysRecorded = totalDaysRecorded;
    }

    public int getTotalDaysPresent() {
        return totalDaysPresent;
    }

    public void setTotalDaysPresent(int totalDaysPresent) {
        this.totalDaysPresent = totalDaysPresent;
    }

    public long getTotalWorkingMinutes() {
        return totalWorkingMinutes;
    }

    public void setTotalWorkingMinutes(long totalWorkingMinutes) {
        this.totalWorkingMinutes = totalWorkingMinutes;
    }

    public double getTotalWorkingHours() {
        return totalWorkingHours;
    }

    public void setTotalWorkingHours(double totalWorkingHours) {
        this.totalWorkingHours = totalWorkingHours;
    }

    public int getLateDays() {
        return lateDays;
    }

    public void setLateDays(int lateDays) {
        this.lateDays = lateDays;
    }

    public int getOvertimeDays() {
        return overtimeDays;
    }

    public void setOvertimeDays(int overtimeDays) {
        this.overtimeDays = overtimeDays;
    }
}
