package com.stTheresaSystem.finance.dto;

import java.math.BigDecimal;
import java.util.UUID;

public record PaymentAllocationResponse(
    UUID id,
    UUID financialTransactionId,
    String transactionReference,
    UUID contributionId,
    BigDecimal allocatedAmount
) {}
