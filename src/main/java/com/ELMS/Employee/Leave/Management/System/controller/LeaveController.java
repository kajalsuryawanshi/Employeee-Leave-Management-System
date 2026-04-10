package com.ELMS.Employee.Leave.Management.System.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.ELMS.Employee.Leave.Management.System.dto.LeaveRequestDTO;
import com.ELMS.Employee.Leave.Management.System.dto.LeaveResponseDTO;
import com.ELMS.Employee.Leave.Management.System.service.LeaveService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/leave")
public class LeaveController {

    @Autowired
    private LeaveService service;

    // ✅ Apply Leave
    @PostMapping("/apply")
    public LeaveResponseDTO applyLeave(
            @Valid @RequestBody LeaveRequestDTO dto) {

        return service.applyLeave(dto);
    }

    // ✅ Approve Leave
    @PutMapping("/approve/{id}")
    public LeaveResponseDTO approveLeave(@PathVariable Long id) {
        return service.approveLeave(id);
    }

}