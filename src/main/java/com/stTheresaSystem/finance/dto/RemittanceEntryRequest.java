package com.stTheresaSystem.finance.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.UUID;

public record RemittanceEntryRequest(
    @NotNull UUID remittanceId,
    @NotNull UUID fundId,
    @NotNull @DecimalMin("0.00") BigDecimal declaredAmount
) {}
