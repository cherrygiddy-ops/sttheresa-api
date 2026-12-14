package com.stTheresaSystem.finance.repository;

import com.stTheresaSystem.finance.entity.BudgetLine;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface BudgetLineRepository extends JpaRepository<BudgetLine, UUID> {
}
