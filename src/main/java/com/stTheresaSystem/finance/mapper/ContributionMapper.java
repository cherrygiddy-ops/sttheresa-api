package com.stTheresaSystem.finance.mapper;

import com.stTheresaSystem.finance.dto.ContributionRequest;
import com.stTheresaSystem.finance.dto.ContributionResponse;
import com.stTheresaSystem.finance.entity.*;
import com.stTheresaSystem.membership.entity.Family;
import com.stTheresaSystem.membership.entity.Member;

import java.math.BigDecimal;

public final class ContributionMapper {

    private ContributionMapper() {}

    public static Contribution toEntity(
            ContributionRequest request,
            Member member,
            Family family,
            FinancialCategory category,
            Fund fund,
            FinancialPeriod financialPeriod
    ) {
        Contribution entity = new Contribution();

        updateEntity(
                entity,
                request,
                member,
                family,
                category,
                fund,
                financialPeriod
        );

        return entity;
    }

    public static void updateEntity(
            Contribution entity,
            ContributionRequest request,
            Member member,
            Family family,
            FinancialCategory category,
            Fund fund,
            FinancialPeriod financialPeriod
    ) {
        entity.setMember(member);
        entity.setFamily(family);
        entity.setCategory(category);
        entity.setFund(fund);
        entity.setFinancialPeriod(financialPeriod);
        entity.setExpectedAmount(request.expectedAmount());
        entity.setDueDate(request.dueDate());
        entity.setDescription(request.description());

        // Status is service-managed and is deliberately not copied
        // from ContributionRequest.
    }

    public static ContributionResponse toResponse(
            Contribution entity,
            BigDecimal paidAmount
    ) {
        BigDecimal paid = paidAmount == null
                ? BigDecimal.ZERO
                : paidAmount;

        BigDecimal outstanding = entity.getExpectedAmount().subtract(paid);

        return new ContributionResponse(
                entity.getId(),
                entity.getMember() != null ? entity.getMember().getId() : null,
                entity.getMember() != null
                        ? entity.getMember().getFullName()
                        : null,
                entity.getFamily() != null ? entity.getFamily().getId() : null,
                entity.getFamily() != null
                        ? entity.getFamily().getFamilyName()
                        : null,
                entity.getCategory().getId(),
                entity.getCategory().getName(),
                entity.getFund().getId(),
                entity.getFund().getName(),
                entity.getFinancialPeriod() != null
                        ? entity.getFinancialPeriod().getId()
                        : null,
                entity.getExpectedAmount(),
                paid,
                outstanding,
                entity.getDueDate(),
                entity.getStatus(),
                entity.getDescription()
        );
    }
}
