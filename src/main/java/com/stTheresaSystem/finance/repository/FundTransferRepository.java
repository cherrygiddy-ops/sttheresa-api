package com.stTheresaSystem.finance.repository;

import com.stTheresaSystem.finance.entity.FundTransfer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface FundTransferRepository extends JpaRepository<FundTransfer, UUID> {
}
