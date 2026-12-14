package com.stTheresaSystem.finance.dto;

import com.stTheresaSystem.finance.entity.ContributionType;
import com.stTheresaSystem.finance.enums.PaymentMethod;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public record MemberFinancialRecordRequest(
    @NotNull UUID memberId,
    @NotNull ContributionType contributionType,
    @NotNull @DecimalMin("0.01") BigDecimal amount,
    @NotNull LocalDate paymentDate,
    @NotNull PaymentMethod paymentMethod,
    @Size(max = 100) String reference,
    @Size(max = 500) String description
) {}