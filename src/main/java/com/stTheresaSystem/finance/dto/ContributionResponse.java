package com.stTheresaSystem.finance.dto;

import com.stTheresaSystem.finance.enums.ContributionStatus;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public record ContributionResponse(
    UUID id,
    UUID memberId,
    String memberName,
    UUID familyId,
    String familyName,
    UUID financialCategoryId,
    String financialCategoryName,
    UUID fundId,
    String fundName,
    UUID financialPeriodId,
    BigDecimal expectedAmount,
    BigDecimal paidAmount,
    BigDecimal outstandingAmount,
    LocalDate dueDate,
    ContributionStatus status,
    String description
) {}
