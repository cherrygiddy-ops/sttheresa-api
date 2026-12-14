package com.stTheresaSystem.finance.repository;

import com.stTheresaSystem.finance.entity.FinancialCategory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface FinancialCategoryRepository extends JpaRepository<FinancialCategory, UUID> {
}
