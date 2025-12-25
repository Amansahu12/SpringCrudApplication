package com.aman.SpringCrudApp.ctl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.aman.SpringCrudApp.dto.EmployeeDto;
import com.aman.SpringCrudApp.service.EmployeeService;

@RestController
@RequestMapping(value = "/api")
public class EmployeeCtl implements EmployeeCtlImpl{

	@Autowired
	EmployeeService service;
	
	@Override
	@PostMapping("/save")
	public ResponseEntity<Map<String, Object>> save(@RequestBody EmployeeDto e) {
		String msg = null;
		Map<String, Object> response = new HashMap<>();
		msg = service.saveEmployee(e);
		response.put("message", msg);
		return ResponseEntity.ok(response);
	}

	@Override
	@PostMapping("/update")
	public ResponseEntity<Map<String, Object>> update(@RequestBody EmployeeDto e) {
		String msg = null;
		Map<String , Object> response = new HashMap<>();
		msg = service.updateEmployee(e);
		response.put("message", msg);
	
		return ResponseEntity.ok(response);
		
	}

	@Override
	@GetMapping("/search")
	public ResponseEntity<Map<String, Object>> search() {
		Map<String, Object> response = new HashMap<>();
		
		if (service.searchAll().size() != 0) {
			List<EmployeeDto> employeelist = service.searchAll();
			response.put("employeelist", employeelist);
		} else {
				response.put("message", "Data not found");
		}
		return ResponseEntity.ok(response);
	} 

	@Override
	@GetMapping("/delete/{id}")
	public ResponseEntity<Map<String, Object>> delete(@PathVariable Long id) {
		
		Map<String, Object> response = new HashMap<>();
	long msg = service.deleteById(id);
		response.put("Message", msg);
		return ResponseEntity.ok(response);
	}

	@Override
	@GetMapping("/searchById/{id}")
	public ResponseEntity<Map<String, Object>> searchById(@PathVariable Long id) {
		Map<String ,Object> response = new HashMap<>();
		Object msg = service.searchById(id);
		response.put("Message", msg);
		return ResponseEntity.ok(response);
	}

	 // Search by Email
    @GetMapping("/searchByEmail")
    public ResponseEntity<EmployeeDto> searchByEmail(@RequestParam String email) {
        EmployeeDto e = service.searchByEmail(email);
        if(e == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(e);
    }
	
	

}
