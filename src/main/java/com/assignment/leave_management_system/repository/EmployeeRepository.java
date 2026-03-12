package com.assignment.leave_management_system.repository;

import com.assignment.leave_management_system.entity.Employee;
import com.assignment.leave_management_system.entity.Manager;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EmployeeRepository extends JpaRepository<Employee,Long> {

    List<Employee> findByManager(Manager manager);

}
