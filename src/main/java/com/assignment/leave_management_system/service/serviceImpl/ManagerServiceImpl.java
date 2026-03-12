package com.assignment.leave_management_system.service.serviceImpl;

import com.assignment.leave_management_system.dto.LeaveResponseDTO;
import com.assignment.leave_management_system.entity.LeaveRequest;
import com.assignment.leave_management_system.enums.LeaveStatus;
import com.assignment.leave_management_system.repository.LeaveRequestRepository;
import com.assignment.leave_management_system.service.ManagerService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ManagerServiceImpl implements ManagerService {

    @Autowired
    private LeaveRequestRepository leaveRepository;

    @Override
    public List<LeaveResponseDTO> getPendingLeaves(Long managerId) {

        List<LeaveRequest> leaves =
                leaveRepository.findByEmployee_Manager_IdAndStatus(
                        managerId,
                        LeaveStatus.PENDING);

        return leaves.stream().map(l -> {

            LeaveResponseDTO dto = new LeaveResponseDTO();

            dto.setLeaveId(l.getId());
            dto.setEmployeeName(l.getEmployee().getName());
            dto.setStartDate(l.getStartDate());
            dto.setEndDate(l.getEndDate());
            dto.setLeaveDays(l.getLeaveDays());
            dto.setStatus(l.getStatus().name());

            return dto;

        }).collect(Collectors.toList());
    }

    @Override
    public String approveLeave(Long leaveId) {

        LeaveRequest leave = leaveRepository.findById(leaveId)
                .orElseThrow(() -> new RuntimeException("Leave not found"));

        leave.setStatus(LeaveStatus.APPROVED);

        var employee = leave.getEmployee();

        employee.setLeaveBalance(
                employee.getLeaveBalance() - leave.getLeaveDays()
        );

        leaveRepository.save(leave);

        return "Leave Approved";
    }

    @Override
    public String rejectLeave(Long leaveId) {

        LeaveRequest leave = leaveRepository.findById(leaveId)
                .orElseThrow(() -> new RuntimeException("Leave not found"));

        leave.setStatus(LeaveStatus.REJECTED);

        leaveRepository.save(leave);

        return "Leave Rejected";
    }
}