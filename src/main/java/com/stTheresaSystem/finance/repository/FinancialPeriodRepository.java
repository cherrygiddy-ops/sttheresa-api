package com.stTheresaSystem.finance.repository;

import com.stTheresaSystem.finance.entity.FinancialPeriod;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface FinancialPeriodRepository extends JpaRepository<FinancialPeriod, UUID> {
}
