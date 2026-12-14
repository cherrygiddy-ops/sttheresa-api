package com.stTheresaSystem.finance.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public record JournalEntryRequest(
    @NotBlank String reference,
    @NotNull LocalDate entryDate,
    String description
) {}
