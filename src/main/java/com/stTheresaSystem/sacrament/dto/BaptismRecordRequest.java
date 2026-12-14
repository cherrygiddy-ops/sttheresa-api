package com.stTheresaSystem.sacrament.dto;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import java.util.UUID;

public record BaptismRecordRequest(
    @NotNull UUID memberId,
    @NotNull UUID parishId,
    @NotNull LocalDate baptismDate,
    String baptismChurch,
    String ministerName,
    String fatherName,
    String motherName,
    String godfatherName,
    String godmotherName,
    String registerNumber,
    String remarks
) {}
