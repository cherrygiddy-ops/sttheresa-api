package com.stTheresaSystem.pastoral.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import java.util.UUID;

public record PastoralProgrammeRequest(
    @NotBlank @Size(max = 100) String name,
    @NotBlank @Size(max = 50) String code,
    @NotNull UUID parishId,
    @NotNull LocalDate startDate,
    @NotNull LocalDate endDate,
    String objectives,
    UUID coordinatorId
) {}
