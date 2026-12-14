package com.stTheresaSystem.sacrament.repository;

import com.stTheresaSystem.sacrament.entity.ConfirmationRecord;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ConfirmationRecordRepository extends JpaRepository<ConfirmationRecord, UUID> {
}
