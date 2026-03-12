package com.assignment.leave_management_system.service;

import com.assignment.leave_management_system.dto.LeaveRequestDTO;
import com.assignment.leave_management_system.dto.LeaveResponseDTO;

import java.util.List;

public interface LeaveService {

    LeaveResponseDTO applyLeave(LeaveRequestDTO dto);

    List<LeaveResponseDTO> getEmployeeLeaves(Long employeeId);

    String cancelLeave(Long leaveId);


}