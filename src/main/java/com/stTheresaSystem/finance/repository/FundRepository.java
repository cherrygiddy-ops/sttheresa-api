package com.stTheresaSystem.finance.repository;

import com.stTheresaSystem.finance.entity.Fund;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface FundRepository extends JpaRepository<Fund, UUID> {
}
