package com.stTheresaSystem.sacrament.dto;

import java.time.LocalDate;
import java.util.UUID;

public record ConfirmationRecordResponse(
    UUID id,
    UUID memberId,
    String memberName,
    UUID parishId,
    String parishName,
    LocalDate confirmationDate,
    String church,
    String bishopName,
    String sponsorName,
    String registerNumber,
    String remarks
) {}
