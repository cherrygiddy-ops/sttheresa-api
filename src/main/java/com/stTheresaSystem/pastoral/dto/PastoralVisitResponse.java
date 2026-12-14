package com.stTheresaSystem.pastoral.dto;

import com.stTheresaSystem.pastoral.enums.VisitType;
import java.time.LocalDate;
import java.util.UUID;

public record PastoralVisitResponse(
    UUID id,
    UUID parishId,
    UUID familyId,
    UUID memberId,
    VisitType visitType,
    LocalDate visitDate,
    UUID visitedBy,
    LocalDate nextVisitDate
) {}
