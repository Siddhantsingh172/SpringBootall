package com.cg.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.cg.entity.Billing;

public interface BillingRepository extends JpaRepository<Billing, Long> {
}