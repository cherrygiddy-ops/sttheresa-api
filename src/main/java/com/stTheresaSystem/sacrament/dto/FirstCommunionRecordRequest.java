package com.stTheresaSystem.sacrament.dto;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import java.util.UUID;

public record FirstCommunionRecordRequest(
    @NotNull UUID memberId,
    @NotNull UUID parishId,
    @NotNull LocalDate communionDate,
    String church,
    String ministerName,
    String registerNumber,
    String remarks
) {}
