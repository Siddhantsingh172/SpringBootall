package com.cg.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.cg.entity.Billing;
import com.cg.service.BillingService;

@RestController
@RequestMapping("/api/billing")
public class BillingController {

    @Autowired
    private BillingService service;

    @PostMapping
    public Billing generate(@RequestBody Billing bill) {
        return service.generateBill(bill);
    }
}