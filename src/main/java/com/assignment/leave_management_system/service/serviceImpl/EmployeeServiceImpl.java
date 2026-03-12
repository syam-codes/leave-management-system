package com.assignment.leave_management_system.service.serviceImpl;

import com.assignment.leave_management_system.dto.EmployeeDTO;
import com.assignment.leave_management_system.entity.Employee;
import com.assignment.leave_management_system.entity.Manager;
import com.assignment.leave_management_system.repository.EmployeeRepository;
import com.assignment.leave_management_system.repository.LeaveRequestRepository;
import com.assignment.leave_management_system.repository.ManagerRepository;
import com.assignment.leave_management_system.service.EmployeeService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private ManagerRepository managerRepository;

    @Override
    public EmployeeDTO createEmployee(EmployeeDTO dto) {

        Manager manager = managerRepository.findById(dto.getManagerId())
                .orElseThrow(() -> new RuntimeException("Manager not found"));

        Employee emp = new Employee();
        emp.setName(dto.getName());
        emp.setEmail(dto.getEmail());
        emp.setJoinDate(dto.getJoinDate());
        emp.setLeaveBalance(20.0);
        emp.setManager(manager);

        employeeRepository.save(emp);

        dto.setId(emp.getId());
        return dto;
    }

    @Override
    public EmployeeDTO getEmployee(Long id) {

        Employee emp = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        EmployeeDTO dto = new EmployeeDTO();
        dto.setId(emp.getId());
        dto.setName(emp.getName());
        dto.setEmail(emp.getEmail());
        dto.setJoinDate(emp.getJoinDate());
        dto.setLeaveBalance(emp.getLeaveBalance());

        return dto;
    }
}