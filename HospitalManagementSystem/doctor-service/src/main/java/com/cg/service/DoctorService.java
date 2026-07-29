package com.cg.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cg.entity.Doctor;
import com.cg.repository.DoctorRepository;

@Service
public class DoctorService {

    @Autowired
    private DoctorRepository repo;

    public Doctor create(Doctor d) {
        return repo.save(d);
    }

    public Doctor get(Long id) {
        return repo.findById(id).orElse(null);
    }

    public List<Doctor> getAll() {
        return repo.findAll();
    }

    public Doctor update(Long id, Doctor d) {
        d.setId(id);
        return repo.save(d);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}