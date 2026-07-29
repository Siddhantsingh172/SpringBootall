package com.cg.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.cg.entity.Patient;

public interface PatientRepository extends JpaRepository<Patient, Long> {
}