package com.assignment.leave_management_system.controller;
import com.assignment.leave_management_system.dto.LeaveRequestDTO;
import com.assignment.leave_management_system.dto.LeaveResponseDTO;
import com.assignment.leave_management_system.service.LeaveService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/leaves")
public class LeaveController {

    @Autowired
    private LeaveService leaveService;

    @PostMapping("/apply")
    public LeaveResponseDTO applyLeave(@RequestBody LeaveRequestDTO dto) {
        return leaveService.applyLeave(dto);
    }

    @GetMapping("/employee/{employeeId}")
    public List<LeaveResponseDTO> getEmployeeLeaves(@PathVariable Long employeeId) {
        return leaveService.getEmployeeLeaves(employeeId);
    }

    @PutMapping("/cancel/{leaveId}")
    public String cancelLeave(@PathVariable Long leaveId) {
        return leaveService.cancelLeave(leaveId);
    }

}