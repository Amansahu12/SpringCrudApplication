package com.aman.SpringCrudApp.service;

import java.util.List;
import java.util.Optional;

import com.aman.SpringCrudApp.dto.EmployeeDto;

public interface EmployeeServiceImpl {

	String saveEmployee(EmployeeDto e);
	String updateEmployee(EmployeeDto e);
	Long deleteById(Long id);
	List<EmployeeDto>searchAll();
	EmployeeDto searchById(Long id);
	EmployeeDto searchById2(Long id);
	EmployeeDto searchByEmail(String email);
	 Optional<EmployeeDto> findByEmail(String email);
	
}
