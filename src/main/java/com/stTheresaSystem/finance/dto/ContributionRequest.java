package com.stTheresaSystem.finance.dto;

import com.stTheresaSystem.finance.enums.ContributionStatus;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.DecimalMin;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public record ContributionRequest(
    UUID memberId,
    UUID familyId,
    @NotNull UUID financialCategoryId,
    @NotNull UUID fundId,
    UUID financialPeriodId,
    @NotNull @DecimalMin(value = "0.01") BigDecimal expectedAmount,
    LocalDate dueDate,
    ContributionStatus status,
    String description
) {}
