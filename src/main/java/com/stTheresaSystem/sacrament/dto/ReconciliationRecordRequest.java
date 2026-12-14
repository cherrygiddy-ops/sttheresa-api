package com.stTheresaSystem.sacrament.dto;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import java.util.UUID;

public record ReconciliationRecordRequest(
    @NotNull UUID memberId,
    @NotNull UUID parishId,
    @NotNull LocalDate celebrationDate,
    String ministerName,
    String remarks
) {}
