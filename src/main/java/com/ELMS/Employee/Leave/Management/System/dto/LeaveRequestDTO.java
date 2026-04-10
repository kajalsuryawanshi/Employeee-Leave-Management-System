package com.ELMS.Employee.Leave.Management.System.dto;

import java.time.LocalDate;


import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;

public class LeaveRequestDTO {

	@NotNull(message = "Employee ID is required")
	private Long empId;
	
	
	@NotNull(message ="Start date required")
	@FutureOrPresent(message = "Start Date must be today or future")
	private LocalDate startDate;
	
	@NotNull(message = "End date required")
	private LocalDate endDate;

	public Long getEmpId() {
		return empId;
	}

	public void setEmpId(Long empId) {
		this.empId = empId;
	}

	public LocalDate getStartDate() {
		return startDate;
	}

	public void setStartDate(LocalDate startDate) {
		this.startDate = startDate;
	}

	public LocalDate getEndDate() {
		return endDate;
	}

	public void setEndDate(LocalDate endDate) {
		this.endDate = endDate;
	}
	
	
	

	}
	


