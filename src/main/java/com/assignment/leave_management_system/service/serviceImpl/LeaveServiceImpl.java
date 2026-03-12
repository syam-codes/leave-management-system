package com.assignment.leave_management_system.service.serviceImpl;

import com.assignment.leave_management_system.dto.LeaveRequestDTO;
import com.assignment.leave_management_system.dto.LeaveResponseDTO;
import com.assignment.leave_management_system.entity.Employee;
import com.assignment.leave_management_system.entity.Holiday;
import com.assignment.leave_management_system.entity.LeaveRequest;
import com.assignment.leave_management_system.enums.LeaveStatus;
import com.assignment.leave_management_system.repository.EmployeeRepository;
import com.assignment.leave_management_system.repository.HolidayRepository;
import com.assignment.leave_management_system.repository.LeaveRequestRepository;
import com.assignment.leave_management_system.service.LeaveService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class LeaveServiceImpl implements LeaveService {

    @Autowired
    private LeaveRequestRepository leaveRepository;

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private HolidayRepository holidayRepository;

    @Override
    public LeaveResponseDTO applyLeave(LeaveRequestDTO dto) {

        Employee emp = employeeRepository.findById(dto.getEmployeeId())
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        boolean overlapping = leaveRepository
                .existsByEmployee_IdAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
                        dto.getEmployeeId(),
                        dto.getEndDate(),
                        dto.getStartDate()
                );

        if (overlapping) {
            throw new RuntimeException("Leave already exists for selected dates");
        }

        int leaveDays = calculateLeaveDays(dto.getStartDate(), dto.getEndDate());

        if (leaveDays <= 0) {
            throw new RuntimeException("Leave duration contains only weekends or holidays");
        }

        if (emp.getLeaveBalance() < leaveDays) {
            throw new RuntimeException("Insufficient leave balance");
        }

        LeaveRequest leave = new LeaveRequest();

        leave.setEmployee(emp);
        leave.setStartDate(dto.getStartDate());
        leave.setEndDate(dto.getEndDate());
        leave.setLeaveDays(leaveDays);
        leave.setStatus(LeaveStatus.PENDING);

        leaveRepository.save(leave);

        LeaveResponseDTO response = new LeaveResponseDTO();

        response.setLeaveId(leave.getId());
        response.setEmployeeName(emp.getName());
        response.setStartDate(leave.getStartDate());
        response.setEndDate(leave.getEndDate());
        response.setLeaveDays(leaveDays);
        response.setStatus("PENDING");

        return response;
    }

    @Override
    public List<LeaveResponseDTO> getEmployeeLeaves(Long employeeId) {

        Employee emp = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        List<LeaveRequest> leaves = leaveRepository.findByEmployee(emp);

        return leaves.stream().map(l -> {

            LeaveResponseDTO dto = new LeaveResponseDTO();

            dto.setLeaveId(l.getId());
            dto.setEmployeeName(emp.getName());
            dto.setStartDate(l.getStartDate());
            dto.setEndDate(l.getEndDate());
            dto.setLeaveDays(l.getLeaveDays());
            dto.setStatus(l.getStatus().name());

            return dto;

        }).collect(Collectors.toList());
    }

    private int calculateLeaveDays(LocalDate start, LocalDate end) {

        List<Holiday> holidays =
                holidayRepository.findByHolidayDateBetween(start, end);

        Set<LocalDate> holidayDates =
                holidays.stream()
                        .map(Holiday::getHolidayDate)
                        .collect(Collectors.toSet());

        int leaveDays = 0;

        for (LocalDate date = start; !date.isAfter(end); date = date.plusDays(1)) {

            DayOfWeek day = date.getDayOfWeek();

            boolean isWeekend =
                    day == DayOfWeek.SATURDAY || day == DayOfWeek.SUNDAY;

            boolean isHoliday = holidayDates.contains(date);

            if (!isWeekend && !isHoliday) {
                leaveDays++;
            }
        }

        return leaveDays;
    }

    @Override
    public String cancelLeave(Long leaveId) {

        LeaveRequest leave = leaveRepository.findById(leaveId)
                .orElseThrow(() -> new RuntimeException("Leave not found"));

        if (leave.getStatus() == LeaveStatus.CANCELLED) {
            throw new RuntimeException("Leave already cancelled");
        }

        Employee employee = leave.getEmployee();

        // restore leave balance if already approved
        if (leave.getStatus() == LeaveStatus.APPROVED) {

            employee.setLeaveBalance(
                    employee.getLeaveBalance() + leave.getLeaveDays()
            );
        }

        leave.setStatus(LeaveStatus.CANCELLED);

        leaveRepository.save(leave);

        return "Leave cancelled successfully";
    }
}