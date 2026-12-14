package com.stTheresaSystem.sacrament.dto;

import java.time.LocalDate;
import java.util.UUID;

public record ReconciliationRecordResponse(
    UUID id,
    UUID memberId,
    UUID parishId,
    LocalDate celebrationDate
) {}
