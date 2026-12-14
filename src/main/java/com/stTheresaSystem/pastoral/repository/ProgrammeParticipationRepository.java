package com.stTheresaSystem.pastoral.repository;

import com.stTheresaSystem.pastoral.entity.ProgrammeParticipation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ProgrammeParticipationRepository extends JpaRepository<ProgrammeParticipation, UUID> {
}
