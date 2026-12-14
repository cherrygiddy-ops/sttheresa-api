package com.stTheresaSystem.finance.repository;

import com.stTheresaSystem.finance.entity.JournalLine;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface JournalLineRepository extends JpaRepository<JournalLine, UUID> {
}
