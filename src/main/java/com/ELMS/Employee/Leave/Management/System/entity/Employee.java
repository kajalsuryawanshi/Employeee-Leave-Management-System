package com.ELMS.Employee.Leave.Management.System.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Data;

@Entity

public class Employee {

	@Id
	@GeneratedValue
	private Long id;

	private String name;
	private int LeaveBalance;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getLeaveBalance() {
		return LeaveBalance;
	}

	public void setLeaveBalance(int leaveBalance) {
		LeaveBalance = leaveBalance;
	}

}
