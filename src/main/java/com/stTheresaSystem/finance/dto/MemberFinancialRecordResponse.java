package com.stTheresaSystem.finance.dto;

import com.stTheresaSystem.finance.entity.ContributionType;
import com.stTheresaSystem.finance.enums.PaymentMethod;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public record MemberFinancialRecordResponse(
    UUID id,
    UUID memberId,
    String nationalId,
    String memberName,
    ContributionType contributionType,
    BigDecimal amount,
    LocalDate paymentDate,
    PaymentMethod paymentMethod,
    String reference,
    String description
) {}