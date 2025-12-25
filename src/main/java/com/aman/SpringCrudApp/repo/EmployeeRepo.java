package com.aman.SpringCrudApp.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.aman.SpringCrudApp.dto.EmployeeDto;

@Repository
public interface EmployeeRepo extends JpaRepository<EmployeeDto,Long> , EmployeeDaoImpl{

}
