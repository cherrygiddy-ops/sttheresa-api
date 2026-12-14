package com.stTheresaSystem.sacrament.dto;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import java.util.UUID;

public record MarriageRecordRequest(
    @NotNull UUID husbandId,
    @NotNull UUID wifeId,
    @NotNull UUID parishId,
    @NotNull LocalDate marriageDate,
    String church,
    String officiatingMinister,
    String registerNumber,
    String remarks
) {}
