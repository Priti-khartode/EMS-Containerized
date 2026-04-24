package com.doc.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.doc.Entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

	
	
}
