package com.ELMS.Employee.Leave.Management.System.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ELMS.Employee.Leave.Management.System.entity.LeaveRequest;

public interface LeaveRepository extends JpaRepository<LeaveRequest, Long>{
	
	List<LeaveRequest> findByEmployeeId(Long empId);
	
	
	List<LeaveRequest> findOverlappingLeaves(Long empId,
			                                  LocalDate startDate ,
			                                  LocalDate endDate);
	
	
	

}
