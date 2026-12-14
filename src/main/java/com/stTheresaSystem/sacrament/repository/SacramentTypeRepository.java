package com.stTheresaSystem.sacrament.repository;

import com.stTheresaSystem.sacrament.entity.SacramentType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface SacramentTypeRepository extends JpaRepository<SacramentType, UUID> {
}
