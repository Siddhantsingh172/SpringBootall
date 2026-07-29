package com.cg.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;

@Entity
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @JsonIgnore   // NOT display empId
    private Long empId;

    @NotBlank(message = "Employee name required")
    private String empName;

    @JsonIgnore   // NOT display empSal
    private double empSal;

    @Email(message = "Invalid email")
    @JsonIgnore   // NOT display email
    private String email;

    @NotBlank(message = "Designation required")
    private String designation;

    @Embedded
    @Valid
    private Address address;

    // Getters and Setters
    public Long getEmpId() { return empId; }
    public void setEmpId(Long empId) { this.empId = empId; }

    public String getEmpName() { return empName; }
    public void setEmpName(String empName) { this.empName = empName; }

    public double getEmpSal() { return empSal; }
    public void setEmpSal(double empSal) { this.empSal = empSal; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getDesignation() { return designation; }
    public void setDesignation(String designation) { this.designation = designation; }

    public Address getAddress() { return address; }
    public void setAddress(Address address) { this.address = address; }
}