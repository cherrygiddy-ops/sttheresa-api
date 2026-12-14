package com.stTheresaSystem.finance.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record ReceiptResponse(
    UUID id,
    String receiptNumber,
    UUID financialTransactionId,
    String transactionReference,
    BigDecimal amount,
    LocalDateTime issuedAt,
    String issuedBy,
    String remarks
) {}
