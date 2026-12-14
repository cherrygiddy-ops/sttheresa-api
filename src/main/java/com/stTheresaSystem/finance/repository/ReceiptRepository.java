package com.stTheresaSystem.finance.repository;

import com.stTheresaSystem.finance.entity.Receipt;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ReceiptRepository extends JpaRepository<Receipt, UUID> {
}
