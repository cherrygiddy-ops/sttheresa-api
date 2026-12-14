package com.stTheresaSystem.finance.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public record RemittanceRequest(
    UUID subParishId,
    UUID smallChristianCommunityId,
    @NotNull LocalDate remittanceDate,
    @NotNull @DecimalMin("0.00") BigDecimal declaredAmount,
    String description
) {}
