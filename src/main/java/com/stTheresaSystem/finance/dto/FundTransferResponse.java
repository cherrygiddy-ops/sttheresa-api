package com.stTheresaSystem.finance.dto;

import com.stTheresaSystem.finance.enums.TransferStatus;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public record FundTransferResponse(
    UUID id,
    String reference,
    UUID sourceAccountId,
    String sourceAccountName,
    UUID destinationAccountId,
    String destinationAccountName,
    UUID fundId,
    String fundName,
    BigDecimal amount,
    LocalDate transferDate,
    TransferStatus status,
    UUID relatedTransactionId,
    String description
) {}
