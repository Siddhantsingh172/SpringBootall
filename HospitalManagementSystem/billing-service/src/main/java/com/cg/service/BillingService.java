package com.cg.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cg.entity.Billing;
import com.cg.repository.BillingRepository;
import com.cg.publisher.BillingPublisher;

@Service
public class BillingService {

    @Autowired
    private BillingRepository repo;

    @Autowired
    private BillingPublisher publisher;

    public Billing generateBill(Billing bill) {

        // Calculate total
        bill.setTotalAmount(bill.getDoctorFee() + bill.getLabFee());

        // Save to DB
        Billing saved = repo.save(bill);

        // Send event to RabbitMQ
        publisher.sendEvent(saved);

        return saved;
    }
}