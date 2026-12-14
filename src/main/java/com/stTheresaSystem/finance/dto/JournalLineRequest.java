package com.stTheresaSystem.finance.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.UUID;

public record JournalLineRequest(
    @NotNull UUID journalEntryId,
    @NotNull UUID ledgerAccountId,
    @NotNull @DecimalMin("0.00") BigDecimal debitAmount,
    @NotNull @DecimalMin("0.00") BigDecimal creditAmount,
    UUID fundId,
    String description
) {}
