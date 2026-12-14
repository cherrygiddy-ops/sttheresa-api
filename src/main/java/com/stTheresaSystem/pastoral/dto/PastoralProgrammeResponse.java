package com.stTheresaSystem.pastoral.dto;

import com.stTheresaSystem.pastoral.enums.ProgrammeStatus;
import java.time.LocalDate;
import java.util.UUID;

public record PastoralProgrammeResponse(
    UUID id,
    String name,
    String code,
    UUID parishId,
    String parishName,
    LocalDate startDate,
    LocalDate endDate,
    ProgrammeStatus status,
    String objectives,
    UUID coordinatorId,
    boolean active
) {}
