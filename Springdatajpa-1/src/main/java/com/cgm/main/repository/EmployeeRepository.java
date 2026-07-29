package com.cgm.main.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cgm.main.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
}