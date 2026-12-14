package com.stTheresaSystem.finance.mapper;

import com.stTheresaSystem.finance.dto.FinancialTransactionRequest;
import com.stTheresaSystem.finance.dto.FinancialTransactionResponse;
import com.stTheresaSystem.finance.entity.FinancialAccount;
import com.stTheresaSystem.finance.entity.FinancialCategory;
import com.stTheresaSystem.finance.entity.FinancialTransaction;
import com.stTheresaSystem.finance.entity.Fund;

public final class FinancialTransactionMapper {

    private FinancialTransactionMapper() {}

    public static FinancialTransaction toEntity(
            FinancialTransactionRequest request,
            FinancialAccount account,
            Fund fund,
            FinancialCategory category
    ) {
        FinancialTransaction entity = new FinancialTransaction();

        updateEntity(entity, request, account, fund, category);

        return entity;
    }

    public static void updateEntity(
            FinancialTransaction entity,
            FinancialTransactionRequest request,
            FinancialAccount account,
            Fund fund,
            FinancialCategory category
    ) {
        entity.setReference(request.reference());
        entity.setAccount(account);
        entity.setFund(fund);
        entity.setCategory(category);
        entity.setType(request.transactionType());
        entity.setPaymentMethod(request.paymentMethod());
        entity.setAmount(request.amount());
        entity.setTransactionDate(request.transactionDate().atStartOfDay());
        entity.setExternalReference(request.externalReference());
        entity.setDescription(request.description());

        // Never allow a request to mark a transaction as posted.
        // Posting is controlled by the financial service.
    }

    public static FinancialTransactionResponse toResponse(
            FinancialTransaction entity
    ) {
        return new FinancialTransactionResponse(
                entity.getId(),
                entity.getReference(),
                entity.getAccount().getId(),
                entity.getAccount().getName(),
                entity.getFund().getId(),
                entity.getFund().getName(),
                entity.getCategory() != null
                        ? entity.getCategory().getId()
                        : null,
                entity.getType(),
                entity.getPaymentMethod(),
                entity.getAmount(),
                entity.getTransactionDate().toLocalDate(),
                entity.getExternalReference(),
                entity.getDescription(),
                entity.isPosted()
        );
    }
}
