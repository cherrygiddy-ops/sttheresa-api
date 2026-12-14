package com.stTheresaSystem.finance.dto;

import com.stTheresaSystem.finance.enums.AccountClass;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.UUID;

public record LedgerAccountRequest(
    @NotBlank String accountCode,
    @NotBlank String accountName,
    @NotNull AccountClass accountClass,
    UUID parentAccountId,
    boolean systemAccount,
    String description
) {}
