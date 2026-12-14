package com.stTheresaSystem.finance.dto;

import com.stTheresaSystem.finance.enums.PaymentMethod;
import com.stTheresaSystem.finance.enums.TransactionType;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public record FinancialTransactionResponse(
    UUID id,
    String reference,
    UUID financialAccountId,
    String financialAccountName,
    UUID fundId,
    String fundName,
    UUID financialCategoryId,
    TransactionType transactionType,
    PaymentMethod paymentMethod,
    BigDecimal amount,
    LocalDate transactionDate,
    String externalReference,
    String description,
    boolean posted
) {}
