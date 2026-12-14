package com.stTheresaSystem.pastoral.repository;

import com.stTheresaSystem.pastoral.entity.PastoralVisit;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface PastoralVisitRepository extends JpaRepository<PastoralVisit, UUID> {
}
