package com.stTheresaSystem.finance.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public record FundTransferRequest(
    @NotBlank String reference,
    @NotNull UUID sourceAccountId,
    @NotNull UUID destinationAccountId,
    @NotNull UUID fundId,
    @NotNull @DecimalMin("0.01") BigDecimal amount,
    @NotNull LocalDate transferDate,
    String description
) {}
