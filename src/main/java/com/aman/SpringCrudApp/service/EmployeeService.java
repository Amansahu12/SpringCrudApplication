package com.aman.SpringCrudApp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.aman.SpringCrudApp.dto.EmployeeDto;
import com.aman.SpringCrudApp.repo.EmployeeRepo;

@Service
public class EmployeeService implements EmployeeServiceImpl {

	@Autowired
	EmployeeRepo repo;

	@Override
	public String saveEmployee(EmployeeDto e) {
		String res = null;
		if (e != null && e.getEmail() != "") {
			repo.save(e);
			res = "Data save";
		} else {
			res = "Data is empty";
		}
		return res;
	}

	@Override
	public String updateEmployee(EmployeeDto e) {

		String res = null;
		System.out.println(e);
		if (e != null && e.getId() != null) {
			EmployeeDto dto = searchById(e.getId());
			if (dto != null) {
				// lname
				if (e.getLname() != null && e.getLname() != "" && e.getLname().length() != 0) {

				} else {
					e.setLname(dto.getLname());
				}
				// fname
				if (e.getFname() != null && e.getFname() != "" && e.getFname().length() != 0) {

				} else {
					e.setFname(dto.getFname());
				}
				// lname
				if (e.getFname() != null && e.getFname() != "" && e.getFname().length() != 0) {

				} else {
					e.setFname(dto.getFname());
				}
				// age
				if (e.getAge() != 0) {

				} else {
					e.setAge(dto.getAge());
				}
				// Email
				if (e.getEmail() != null && e.getEmail() != "" && e.getEmail().length() != 0) {

				} else {
					e.setEmail(dto.getEmail());
				}
				// Address
				if (e.getAddress() != null && e.getAddress() != "" && e.getAddress().length() != 0) {

				} else {
					e.setAddress(dto.getAddress());
				}
				// getCity
				if (e.getCity() != null && e.getCity() != "" && e.getCity().length() != 0) {

				} else {
					e.setCity(dto.getCity());
					;
				}
				// getState
				if (e.getState() != null && e.getState() != "" && e.getState().length() != 0) {

				} else {
					e.setState(dto.getState());
				}
				// isStatus
				if (e.isStatus()) {

				} else {
					e.setStatus(dto.isStatus());
				}
				// getSalary
				if (e.getSalary() != 0) {

				} else {
					e.setSalary(dto.getSalary());
				}

				repo.save(e);
				res = "data update";
			} else {
				res = "Employee Id Does Not Exists ";
			}

		} else {
			res = "Employee Id null Or Zero ";
		}
		return res;
	}

	@Override
	public Long deleteById(Long id) {
		Long res = 0L;

		if (id != 0) {
			repo.deleteById(id);
			res = id;
		} else {
			res = 0L;
		}
		return res;
	}
	@Override
	public EmployeeDto searchById2(Long id) {
	Optional<EmployeeDto> dto = null;
	
	if (id != 0) {
		dto = repo.findById(id);	
		
	}
	
		return dto.get();
	}
	@Override
	public List<EmployeeDto> searchAll() {
		List<EmployeeDto> employeelist = repo.findAll();
		return employeelist;
	}

	@Override
	public EmployeeDto searchById(Long id) {
		Optional<EmployeeDto> dto = null;
		if (id != 0) {
			dto = repo.findById(id);
		}
		return dto.get();
	}

	
	  // Search by email
    public EmployeeDto searchByEmail(String email) {
        Optional<EmployeeDto> dto = repo.findByEmail(email);
        return dto.orElse(null);  // Agar null mile to safely return
    }


	

}
