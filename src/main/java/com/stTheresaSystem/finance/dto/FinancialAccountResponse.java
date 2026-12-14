package com.stTheresaSystem.finance.dto;

import com.stTheresaSystem.finance.enums.AccountType;
import java.util.UUID;

public record FinancialAccountResponse(
    UUID id,
    String name,
    AccountType accountType,
    String institution,
    String accountNumber,
    String phoneNumber,
    String currency,
    boolean active
) {}
