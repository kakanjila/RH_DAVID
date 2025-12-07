package com.example.serving_web_content.service.impl;

import com.example.serving_web_content.model.Attendance;
import com.example.serving_web_content.model.Employee;
import com.example.serving_web_content.repository.AttendanceRepository;
import com.example.serving_web_content.service.AttendanceMonthlyReport;
import com.example.serving_web_content.service.AttendanceService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class AttendanceServiceImpl implements AttendanceService {

    private final AttendanceRepository attendanceRepository;

    @Autowired
    public AttendanceServiceImpl(AttendanceRepository attendanceRepository) {
        this.attendanceRepository = attendanceRepository;
    }

    @Override
    public List<Attendance> findAll() {
        return attendanceRepository.findAll();
    }

    @Override
    public Page<Attendance> findAll(Pageable pageable) {
        return attendanceRepository.findAll(pageable);
    }

    @Override
    public Optional<Attendance> findById(Long id) {
        return attendanceRepository.findById(id);
    }

    @Override
    public Attendance save(Attendance attendance) {
        return attendanceRepository.save(attendance);
    }

    @Override
    public Attendance update(Long id, Attendance attendanceDetails) {
        return attendanceRepository.findById(id)
            .map(attendance -> {
                attendance.setStatus(attendanceDetails.getStatus());
                attendance.setTimeIn(attendanceDetails.getTimeIn());
                attendance.setTimeOut(attendanceDetails.getTimeOut());
                attendance.setNotes(attendanceDetails.getNotes());
                return attendanceRepository.save(attendance);
            })
            .orElseThrow(() -> new RuntimeException("Attendance not found with id: " + id));
    }

    @Override
    public void delete(Long id) {
        attendanceRepository.deleteById(id);
    }

    @Override
    public boolean exists(Long id) {
        return attendanceRepository.existsById(id);
    }

    @Override
    public List<Attendance> findByEmployeeAndDateRange(Employee employee, LocalDate startDate, LocalDate endDate) {
        return attendanceRepository.findByEmployeeAndAttendanceDateBetween(employee, startDate, endDate);
    }

    @Override
    public List<Attendance> findByEmployeeAndMonth(Employee employee, int year, int month) {
        LocalDate startDate = LocalDate.of(year, month, 1);
        LocalDate endDate = startDate.withDayOfMonth(startDate.lengthOfMonth());
        return attendanceRepository.findByEmployeeAndAttendanceDateBetween(employee, startDate, endDate);
    }

    @Override
    public List<Attendance> findByEmployeeAndAttendanceDateBetween(Employee employee, LocalDate startDate, LocalDate endDate) {
        return attendanceRepository.findByEmployeeAndAttendanceDateBetween(employee, startDate, endDate);
    }

    @Override
    public List<Attendance> findByEmployeeAndMonth(Long employeeId, int year, int month) {
        LocalDate startDate = LocalDate.of(year, month, 1);
        LocalDate endDate = startDate.withDayOfMonth(startDate.lengthOfMonth());
        return attendanceRepository.findByEmployeeIdAndAttendanceDateBetween(employeeId, startDate, endDate);
    }

    @Override
    public AttendanceMonthlyReport getMonthlyReport(Long employeeId, int year, int month) {
        LocalDate startDate = LocalDate.of(year, month, 1);
        LocalDate endDate = startDate.withDayOfMonth(startDate.lengthOfMonth());
        List<Attendance> attendances = attendanceRepository.findByEmployeeIdAndAttendanceDateBetween(employeeId, startDate, endDate);

        AttendanceMonthlyReport report = new AttendanceMonthlyReport();
        report.setEmployeeId(employeeId);
        report.setYear(year);
        report.setMonth(month);
        report.setTotalDaysRecorded(attendances.size());

        int totalPresent = 0;
        long totalMinutes = 0L;
        int lateDays = 0;
        int overtimeDays = 0;

        for (Attendance att : attendances) {
            if (att.isPresent()) {
                totalPresent++;
            }
            Long mins = att.getWorkingMinutes();
            if (mins != null) {
                totalMinutes += mins;
            }
            if (att.isLate()) {
                lateDays++;
            }
            if (att.isOvertime()) {
                overtimeDays++;
            }
        }

        report.setTotalDaysPresent(totalPresent);
        report.setTotalWorkingMinutes(totalMinutes);
        double hours = totalMinutes / 60.0;
        report.setTotalWorkingHours(Math.round(hours * 100.0) / 100.0);
        report.setLateDays(lateDays);
        report.setOvertimeDays(overtimeDays);

        return report;
    }
}