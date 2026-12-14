package com.stTheresaSystem.sacrament.repository;

import com.stTheresaSystem.sacrament.entity.MarriageRecord;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface MarriageRecordRepository extends JpaRepository<MarriageRecord, UUID> {
}
