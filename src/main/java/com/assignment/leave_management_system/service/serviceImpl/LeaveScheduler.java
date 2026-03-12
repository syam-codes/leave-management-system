package com.assignment.leave_management_system.service.serviceImpl;

import com.assignment.leave_management_system.entity.Employee;
import com.assignment.leave_management_system.repository.EmployeeRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class LeaveScheduler {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Scheduled(cron = "0 0 1 1 * ?")
    public void creditMonthlyLeaves() {

        List<Employee> employees = employeeRepository.findAll();

        for (Employee emp : employees) {

            double newBalance = emp.getLeaveBalance() + 1.5;

            emp.setLeaveBalance(newBalance);

            employeeRepository.save(emp);
        }

        System.out.println("Monthly leave credited successfully");
    }
}