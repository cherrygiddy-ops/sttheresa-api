package com.stTheresaSystem.pastoral.dto;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import java.util.UUID;

public record ProgrammeParticipationRequest(
    @NotNull UUID programmeId,
    @NotNull UUID memberId,
    @NotNull LocalDate registrationDate
) {}
