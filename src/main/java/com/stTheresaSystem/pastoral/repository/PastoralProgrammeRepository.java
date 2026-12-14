package com.stTheresaSystem.pastoral.repository;

import com.stTheresaSystem.pastoral.entity.PastoralProgramme;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface PastoralProgrammeRepository extends JpaRepository<PastoralProgramme, UUID> {
}
