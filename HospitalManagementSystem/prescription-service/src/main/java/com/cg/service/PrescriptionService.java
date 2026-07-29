package com.cg.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cg.entity.Prescription;
import com.cg.repository.PrescriptionRepository;
import com.cg.publisher.PrescriptionPublisher;

@Service
public class PrescriptionService {

    @Autowired
    private PrescriptionRepository repo;

    @Autowired
    private PrescriptionPublisher publisher;

    public Prescription create(Prescription p) {

        Prescription saved = repo.save(p);

        publisher.sendEvent(saved);

        return saved;
    }
}