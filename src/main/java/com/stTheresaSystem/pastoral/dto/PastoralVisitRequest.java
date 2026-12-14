package com.stTheresaSystem.pastoral.dto;

import com.stTheresaSystem.pastoral.enums.VisitType;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import java.util.UUID;

public record PastoralVisitRequest(
    @NotNull UUID parishId,
    UUID familyId,
    UUID memberId,
    @NotNull VisitType visitType,
    @NotNull LocalDate visitDate,
    String purpose,
    String outcome,
    LocalDate nextVisitDate,
    String followUpNotes
) {}
