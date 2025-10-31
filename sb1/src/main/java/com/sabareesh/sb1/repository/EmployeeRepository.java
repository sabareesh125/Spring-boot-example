package com.sabareesh.sb1.repository;

import com.sabareesh.sb1.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
}

