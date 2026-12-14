package com.stTheresaSystem.finance.repository;

import com.stTheresaSystem.finance.entity.FinancialAccount;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface FinancialAccountRepository extends JpaRepository<FinancialAccount, UUID> {
}
