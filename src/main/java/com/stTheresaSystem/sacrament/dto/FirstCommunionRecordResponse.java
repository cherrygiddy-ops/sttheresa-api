package com.stTheresaSystem.sacrament.dto;

import java.time.LocalDate;
import java.util.UUID;

public record FirstCommunionRecordResponse(
    UUID id,
    UUID memberId,
    String memberName,
    UUID parishId,
    String parishName,
    LocalDate communionDate,
    String church,
    String ministerName,
    String registerNumber,
    String remarks
) {}
