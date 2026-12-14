package com.stTheresaSystem.pastoral.dto;

import com.stTheresaSystem.pastoral.enums.ParticipationStatus;
import java.time.LocalDate;
import java.util.UUID;

public record ProgrammeParticipationResponse(
    UUID id,
    UUID programmeId,
    String programmeName,
    UUID memberId,
    String memberName,
    LocalDate registrationDate,
    ParticipationStatus status,
    String remarks
) {}
