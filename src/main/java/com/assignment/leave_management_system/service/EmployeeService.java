package com.assignment.leave_management_system.service;

import com.assignment.leave_management_system.dto.EmployeeDTO;

public interface EmployeeService {

    EmployeeDTO createEmployee(EmployeeDTO employeeDTO);

    EmployeeDTO getEmployee(Long id);

}
