package com.cg.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.cg.entity.Doctor;
import com.cg.service.DoctorService;

@RestController
@RequestMapping("/api/doctors")
public class DoctorController {

    @Autowired
    private DoctorService service;

    @PostMapping
    public Doctor create(@RequestBody Doctor d) {
        return service.create(d);
    }

    @GetMapping("/{id}")
    public Doctor get(@PathVariable Long id) {
        return service.get(id);
    }

    @GetMapping
    public List<Doctor> getAll() {
        return service.getAll();
    }

    @PutMapping("/{id}")
    public Doctor update(@PathVariable Long id, @RequestBody Doctor d) {
        return service.update(id, d);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "Doctor Deleted";
    }
}