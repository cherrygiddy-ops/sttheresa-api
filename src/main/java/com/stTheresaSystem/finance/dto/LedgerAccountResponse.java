package com.stTheresaSystem.finance.dto;

import com.stTheresaSystem.finance.enums.AccountClass;
import java.util.UUID;

public record LedgerAccountResponse(
    UUID id,
    String accountCode,
    String accountName,
    AccountClass accountClass,
    UUID parentAccountId,
    String parentAccountName,
    boolean systemAccount,
    String description,
    boolean active
) {}
