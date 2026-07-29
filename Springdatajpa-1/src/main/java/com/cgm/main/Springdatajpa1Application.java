package com.cgm.main;

import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.cgm.main.entity.Employee;
import com.cgm.main.repository.EmployeeRepository;

@SpringBootApplication
public class Springdatajpa1Application implements CommandLineRunner {

    private final EmployeeRepository repo;

    public Springdatajpa1Application(EmployeeRepository repo) {
        this.repo = repo;
    }

    public static void main(String[] args) {
        SpringApplication.run(Springdatajpa1Application.class, args);
    }

    @Override
    public void run(String... args) throws Exception {

        Employee emp1 = new Employee("Rahul", "IT", 50000);
        Employee emp2 = new Employee("Aman", "HR", 40000);

        repo.save(emp1);
        repo.save(emp2);

        System.out.println("Data Inserted Successfully!");

        List<Employee> employees = repo.findAll();

        for (Employee emp : employees) {
            System.out.println(
                "ID: " + emp.getId() +
                " Name: " + emp.getName() +
                " Department: " + emp.getDepartment() +
                " Salary: " + emp.getSalary()
            );
        }
    }
}