package com.ELMS.Employee.Leave.Management.System.service;

import java.time.temporal.ChronoUnit;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ELMS.Employee.Leave.Management.System.dto.LeaveRequestDTO;
import com.ELMS.Employee.Leave.Management.System.dto.LeaveResponseDTO;
import com.ELMS.Employee.Leave.Management.System.entity.Employee;
import com.ELMS.Employee.Leave.Management.System.entity.LeaveRequest;
import com.ELMS.Employee.Leave.Management.System.entity.LeaveStatus;
import com.ELMS.Employee.Leave.Management.System.mapper.LeaveMapper;
import com.ELMS.Employee.Leave.Management.System.repository.EmployeeRepository;
import com.ELMS.Employee.Leave.Management.System.repository.LeaveRepository;

import jakarta.transaction.Transactional;

@Service
public class LeaveService {

    @Autowired
    private LeaveRepository leaveRepo;

    @Autowired
    private EmployeeRepository empRepo;

    // ✅ APPLY LEAVE
    @Transactional
    public LeaveResponseDTO applyLeave(LeaveRequestDTO dto) {

        Employee emp = empRepo.findById(dto.getEmpId())
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        // ❗ Date validation
        if (dto.getStartDate().isAfter(dto.getEndDate())) {
            throw new RuntimeException("Start date cannot be after end date");
        }

        // ❗ Overlap check
        List<LeaveRequest> overlaps =
                leaveRepo.findOverlappingLeaves(
                        dto.getEmpId(),
                        dto.getStartDate(),
                        dto.getEndDate());

        if (!overlaps.isEmpty()) {
            throw new RuntimeException("Leave dates overlap");
        }

        // ❗ Balance check
        int days = (int) ChronoUnit.DAYS.between(
                dto.getStartDate(),
                dto.getEndDate()) + 1;

        if (emp.getLeaveBalance() < days) {
            throw new RuntimeException("Insufficient leave balance");
        }

        LeaveRequest leave = new LeaveRequest();
        leave.setStartDate(dto.getStartDate());
        leave.setEndDate(dto.getEndDate());
        leave.setStatus(LeaveStatus.PENDING);
        leave.setEmployee(emp);

        LeaveRequest saved = leaveRepo.save(leave);

        return LeaveMapper.toDTO(saved);
    }

    // ✅ APPROVE LEAVE
    @Transactional
    public LeaveResponseDTO approveLeave(Long leaveId) {

        LeaveRequest leave = leaveRepo.findById(leaveId)
                .orElseThrow(() -> new RuntimeException("Leave not found"));

        // ❗ Prevent double approval
        if (leave.getStatus() != LeaveStatus.PENDING) {
            throw new RuntimeException("Leave already processed");
        }

        leave.setStatus(LeaveStatus.APPROVED);

        Employee emp = leave.getEmployee();

        int days = (int) ChronoUnit.DAYS.between(
                leave.getStartDate(),
                leave.getEndDate()) + 1;

        emp.setLeaveBalance(emp.getLeaveBalance() - days);

        LeaveRequest saved = leaveRepo.save(leave);

        return LeaveMapper.toDTO(saved);
    }

    // ✅ GET EMPLOYEE LEAVES (OPTIONAL)
    public List<LeaveRequest> getEmployeeLeaves(Long empId) {
        return leaveRepo.findByEmployeeId(empId);
    }
}