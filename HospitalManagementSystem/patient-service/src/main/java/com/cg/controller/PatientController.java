package com.cg.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.cg.entity.Patient;
import com.cg.service.PatientService;

@RestController
@RequestMapping("/api/patients")
public class PatientController {

    @Autowired
    private PatientService service;

    @PostMapping
    public Patient create(@RequestBody Patient p) {
        return service.create(p);
    }

    @GetMapping("/{id}")
    public Patient get(@PathVariable Long id) {
        return service.get(id);
    }

    @GetMapping
    public List<Patient> getAll() {
        return service.getAll();
    }

    @PutMapping("/{id}")
    public Patient update(@PathVariable Long id, @RequestBody Patient p) {
        return service.update(id, p);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "Patient Deleted";
    }
}