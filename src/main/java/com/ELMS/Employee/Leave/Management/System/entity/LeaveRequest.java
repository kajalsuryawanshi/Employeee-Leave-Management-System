package com.ELMS.Employee.Leave.Management.System.entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Entity
@Data
public class LeaveRequest {
	
	@Id
	@GeneratedValue
	private Long id;
	
	
	private LocalDate startDate;
	private LocalDate endDate;
	
	@Enumerated(EnumType.STRING)
	private LeaveStatus status;
	
	@ManyToOne
	private Employee employee;
	
	
	

}
