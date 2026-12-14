package com.stTheresaSystem.finance.repository;

import com.stTheresaSystem.finance.entity.Remittance;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface RemittanceRepository extends JpaRepository<Remittance, UUID> {
}
