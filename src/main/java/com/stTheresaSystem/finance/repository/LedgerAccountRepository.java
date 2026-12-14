package com.stTheresaSystem.finance.repository;

import com.stTheresaSystem.finance.entity.LedgerAccount;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface LedgerAccountRepository extends JpaRepository<LedgerAccount, UUID> {
}
