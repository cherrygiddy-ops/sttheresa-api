package com.stTheresaSystem.finance.repository;

import com.stTheresaSystem.finance.entity.Budget;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface BudgetRepository extends JpaRepository<Budget, UUID> {
}
