package com.ELMS.Employee.Leave.Management.System.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ELMS.Employee.Leave.Management.System.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long>{

}
