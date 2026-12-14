package com.stTheresaSystem.sacrament.dto;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import java.util.UUID;

public record ConfirmationRecordRequest(
    @NotNull UUID memberId,
    @NotNull UUID parishId,
    @NotNull LocalDate confirmationDate,
    String church,
    String bishopName,
    String sponsorName,
    String registerNumber,
    String remarks
) {}
