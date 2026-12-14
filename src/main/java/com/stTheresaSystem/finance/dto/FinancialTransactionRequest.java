package com.stTheresaSystem.finance.dto;

import com.stTheresaSystem.finance.enums.PaymentMethod;
import com.stTheresaSystem.finance.enums.TransactionType;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public record FinancialTransactionRequest(
    @NotBlank String reference,
    @NotNull UUID financialAccountId,
    @NotNull UUID fundId,
    UUID financialCategoryId,
    @NotNull TransactionType transactionType,
    @NotNull PaymentMethod paymentMethod,
    @NotNull @DecimalMin("0.01") BigDecimal amount,
    @NotNull LocalDate transactionDate,
    String externalReference,
    String description
) {}
