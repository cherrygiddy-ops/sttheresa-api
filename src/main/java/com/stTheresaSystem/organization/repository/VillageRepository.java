package com.stTheresaSystem.organization.repository;

import com.stTheresaSystem.organization.entity.Village;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface VillageRepository extends JpaRepository<Village, UUID> {
}
