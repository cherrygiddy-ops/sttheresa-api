package com.stTheresaSystem.finance.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.UUID;

public record ReceiptRequest(
    @NotBlank String receiptNumber,
    @NotNull UUID financialTransactionId,
    String issuedBy,
    String remarks
) {}
