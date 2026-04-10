package com.ELMS.Employee.Leave.Management.System.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ELMS.Employee.Leave.Management.System.entity.Employee;
import com.ELMS.Employee.Leave.Management.System.repository.EmployeeRepository;

@Service
public class EmployeeService {
	
	@Autowired
	private EmployeeRepository repo;
	
	
	public Employee createEmployee(Employee emp) {
		return repo.save(emp);
	}
	
	public List<Employee>getAllEmployee(){
		return repo.findAll();
	}
	
	public Employee getEmployeeById(Long id) {
		return repo.findById(id)
				.orElseThrow(()-> new RuntimeException("Employee not found"));

	}
}