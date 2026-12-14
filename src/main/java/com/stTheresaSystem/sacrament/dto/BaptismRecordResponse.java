package com.stTheresaSystem.sacrament.dto;

import java.time.LocalDate;
import java.util.UUID;

public record BaptismRecordResponse(
    UUID id,
    UUID memberId,
    String memberName,
    UUID parishId,
    String parishName,
    LocalDate baptismDate,
    String baptismChurch,
    String ministerName,
    String fatherName,
    String motherName,
    String godfatherName,
    String godmotherName,
    String registerNumber,
    String remarks
) {}
