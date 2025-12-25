package com.aman.SpringCrudApp.ctl;

import java.util.Map;

import org.springframework.http.ResponseEntity;

import com.aman.SpringCrudApp.dto.EmployeeDto;

public interface EmployeeCtlImpl {

	ResponseEntity<Map<String, Object>> save(EmployeeDto e);
	ResponseEntity<Map<String, Object>> update(EmployeeDto e);
	ResponseEntity<Map<String, Object>> search();
	ResponseEntity<Map<String, Object>> delete(Long id);
	ResponseEntity<Map<String, Object>> searchById(Long id);
	ResponseEntity<EmployeeDto> searchByEmail(String email);
	
	
	
}
