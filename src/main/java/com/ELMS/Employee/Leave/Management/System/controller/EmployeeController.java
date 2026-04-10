package com.ELMS.Employee.Leave.Management.System.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.service.annotation.GetExchange;

import com.ELMS.Employee.Leave.Management.System.entity.Employee;
import com.ELMS.Employee.Leave.Management.System.service.EmployeeService;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

	@Autowired
	private EmployeeService service;
    
	@PostMapping()
	public Employee create(@RequestBody Employee emp) {
		return service.createEmployee(emp);
	}
	
	@GetMapping
	public List<Employee> getAll(){
		return service.getAllEmployee();
	}
	
	
	@GetMapping("/{id}")
	public Employee getById(@PathVariable  Long id ) {
		return service.getEmployeeById(id);
	}
	
}
