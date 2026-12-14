package com.stTheresaSystem.finance.dto;

import com.stTheresaSystem.finance.enums.JournalStatus;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

public record JournalEntryResponse(
    UUID id,
    String reference,
    LocalDate entryDate,
    String description,
    JournalStatus status,
    LocalDateTime postedAt,
    UUID postedBy,
    UUID reversalOfId
) {}
