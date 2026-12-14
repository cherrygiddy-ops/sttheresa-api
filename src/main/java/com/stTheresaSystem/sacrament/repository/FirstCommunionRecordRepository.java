package com.stTheresaSystem.sacrament.repository;

import com.stTheresaSystem.sacrament.entity.FirstCommunionRecord;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface FirstCommunionRecordRepository extends JpaRepository<FirstCommunionRecord, UUID> {
}
