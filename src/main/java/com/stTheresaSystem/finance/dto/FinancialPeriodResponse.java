package com.stTheresaSystem.finance.dto;

import java.time.LocalDate;
import java.util.UUID;

public record FinancialPeriodResponse(
    UUID id,
    String name,
    LocalDate startDate,
    LocalDate endDate,
    boolean closed,
    boolean active
) {}
