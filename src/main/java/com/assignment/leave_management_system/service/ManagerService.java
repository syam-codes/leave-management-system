package com.assignment.leave_management_system.service;

import com.assignment.leave_management_system.dto.LeaveResponseDTO;
import java.util.List;

public interface ManagerService {

    List<LeaveResponseDTO> getPendingLeaves(Long managerId);

    String approveLeave(Long leaveId);

    String rejectLeave(Long leaveId);

}