package com.assignment.leave_management_system.controller;

import com.assignment.leave_management_system.dto.LeaveResponseDTO;
import com.assignment.leave_management_system.service.ManagerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/managers")
public class ManagerController {

    @Autowired
    private ManagerService managerService;

    @GetMapping("/{managerId}/pending-leaves")
    public List<LeaveResponseDTO> getPendingLeaves(@PathVariable Long managerId) {
        return managerService.getPendingLeaves(managerId);
    }

    @PutMapping("/approve/{leaveId}")
    public String approveLeave(@PathVariable Long leaveId) {
        return managerService.approveLeave(leaveId);
    }

    @PutMapping("/reject/{leaveId}")
    public String rejectLeave(@PathVariable Long leaveId) {
        return managerService.rejectLeave(leaveId);
    }

}
