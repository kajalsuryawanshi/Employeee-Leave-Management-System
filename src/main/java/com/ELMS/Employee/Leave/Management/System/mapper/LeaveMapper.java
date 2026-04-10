package com.ELMS.Employee.Leave.Management.System.mapper;

import com.ELMS.Employee.Leave.Management.System.dto.LeaveResponseDTO;
import com.ELMS.Employee.Leave.Management.System.entity.LeaveRequest;

public class LeaveMapper {
	
	public static LeaveResponseDTO toDTO(LeaveRequest leave) {
		
		LeaveResponseDTO dto = new LeaveResponseDTO();
		
		dto.setId(leave.getId());
		dto.setStartDate(leave.getStartDate());
		dto.setEndDate(leave.getEndDate());
		dto.setStatus(leave.getStatus().name());
		dto.setEmployeeName(leave.getEmployee().getName());
		return dto;
		
		
		
				
	}

}
