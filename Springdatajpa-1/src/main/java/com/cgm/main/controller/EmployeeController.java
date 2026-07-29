package com.cgm.main.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.cgm.main.entity.Employee;
import com.cgm.main.service.EmployeeService;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

    @Autowired
    private EmployeeService service;

    @PostMapping("/addform")
    public String addForm(Employee emp) {
        service.save(emp);
        return "Employee Saved Successfully!";
    }

    @GetMapping
    public List<Employee> getAll() {
        return service.getAll();
    }
}