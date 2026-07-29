package com.cg.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cg.entity.Patient;
import com.cg.repository.PatientRepository;

@Service
public class PatientService {

    @Autowired
    private PatientRepository repo;

    public Patient create(Patient p) {
        return repo.save(p);
    }

    public Patient get(Long id) {
        return repo.findById(id).orElse(null);
    }

    public List<Patient> getAll() {
        return repo.findAll();
    }

    public Patient update(Long id, Patient p) {
        p.setId(id);
        return repo.save(p);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}