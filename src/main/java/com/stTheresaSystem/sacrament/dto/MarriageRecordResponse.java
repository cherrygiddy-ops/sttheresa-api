package com.stTheresaSystem.sacrament.dto;

import java.time.LocalDate;
import java.util.UUID;

public record MarriageRecordResponse(
    UUID id,
    UUID husbandId,
    String husbandName,
    UUID wifeId,
    String wifeName,
    UUID parishId,
    String parishName,
    LocalDate marriageDate,
    String church,
    String officiatingMinister,
    String registerNumber,
    String remarks
) {}
