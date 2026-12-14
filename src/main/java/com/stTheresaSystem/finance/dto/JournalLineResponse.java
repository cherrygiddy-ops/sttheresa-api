package com.stTheresaSystem.finance.dto;

import java.math.BigDecimal;
import java.util.UUID;

public record JournalLineResponse(
    UUID id,
    UUID journalEntryId,
    UUID ledgerAccountId,
    String ledgerAccountName,
    BigDecimal debitAmount,
    BigDecimal creditAmount,
    UUID fundId,
    String fundName,
    String description
) {}
