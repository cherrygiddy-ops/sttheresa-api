package com.stTheresaSystem.finance.repository;

import com.stTheresaSystem.finance.entity.PaymentAllocation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface PaymentAllocationRepository extends JpaRepository<PaymentAllocation, UUID> {
}
