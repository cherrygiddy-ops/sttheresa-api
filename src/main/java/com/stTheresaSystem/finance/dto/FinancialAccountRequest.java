package com.stTheresaSystem.finance.dto;

import com.stTheresaSystem.finance.enums.AccountType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record FinancialAccountRequest(
    @NotBlank @Size(max = 100) String name,
    @NotNull AccountType accountType,
    String institution,
    String accountNumber,
    String phoneNumber,
    @NotBlank @Size(min = 3, max = 3) String currency
) {}
