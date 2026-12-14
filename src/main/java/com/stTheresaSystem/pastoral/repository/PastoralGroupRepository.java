package com.stTheresaSystem.pastoral.repository;

import com.stTheresaSystem.pastoral.entity.PastoralGroup;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface PastoralGroupRepository extends JpaRepository<PastoralGroup, UUID> {
}
