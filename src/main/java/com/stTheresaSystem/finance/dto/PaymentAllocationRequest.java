package com.stTheresaSystem.finance.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.UUID;

public record PaymentAllocationRequest(
    @NotNull UUID financialTransactionId,
    @NotNull UUID contributionId,
    @NotNull @DecimalMin("0.01") BigDecimal allocatedAmount
) {}
