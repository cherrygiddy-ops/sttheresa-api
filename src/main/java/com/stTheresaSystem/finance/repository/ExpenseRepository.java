package com.stTheresaSystem.finance.repository;

import com.stTheresaSystem.finance.entity.Expense;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ExpenseRepository extends JpaRepository<Expense, UUID> {
}
