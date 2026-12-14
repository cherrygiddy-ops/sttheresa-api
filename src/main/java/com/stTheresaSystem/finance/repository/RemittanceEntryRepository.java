package com.stTheresaSystem.finance.repository;

import com.stTheresaSystem.finance.entity.RemittanceEntry;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface RemittanceEntryRepository extends JpaRepository<RemittanceEntry, UUID> {
}
