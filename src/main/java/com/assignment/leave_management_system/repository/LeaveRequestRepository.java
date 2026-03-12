package com.assignment.leave_management_system.repository;


import com.assignment.leave_management_system.entity.Employee;
import com.assignment.leave_management_system.entity.LeaveRequest;
import com.assignment.leave_management_system.entity.Manager;
import com.assignment.leave_management_system.enums.LeaveStatus;

import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface LeaveRequestRepository extends JpaRepository<LeaveRequest, Long> {

    List<LeaveRequest> findByEmployee(Employee employee);

    List<LeaveRequest> findByStatus(LeaveStatus status);

    List<LeaveRequest> findByEmployee_Manager_IdAndStatus(
            Long managerId,
            LeaveStatus status
    );

    boolean existsByEmployee_IdAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
            Long employeeId,
            LocalDate endDate,
            LocalDate startDate
    );
}
