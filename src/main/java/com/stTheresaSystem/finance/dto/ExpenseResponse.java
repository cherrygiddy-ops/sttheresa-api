package com.stTheresaSystem.finance.dto;

import com.stTheresaSystem.finance.enums.ExpenseStatus;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

public record ExpenseResponse(
    UUID id,
    String title,
    BigDecimal amount,
    UUID fundId,
    String fundName,
    UUID financialAccountId,
    String financialAccountName,
    LocalDate expenseDate,
    String description,
    ExpenseStatus status,
    UUID approvedBy,
    LocalDate paidDate,
    String paymentReference
) {}
