package com.aman.SpringCrudApp.repo;

import java.util.List;

import com.aman.SpringCrudApp.dto.EmployeeDto;

public interface EmployeeDaoImpl {

	abstract List<EmployeeDto> findByFname(String fname);
	abstract List<EmployeeDto> findByEmail(String email);
	abstract List<EmployeeDto> findBySalary(double salary);
	abstract boolean existsByEmail(String email);
		
}
