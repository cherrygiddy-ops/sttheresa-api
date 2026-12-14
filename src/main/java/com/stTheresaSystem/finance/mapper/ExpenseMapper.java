package com.stTheresaSystem.finance.mapper;

import com.stTheresaSystem.finance.dto.ExpenseRequest;
import com.stTheresaSystem.finance.dto.ExpenseResponse;
import com.stTheresaSystem.finance.entity.Expense;
import com.stTheresaSystem.finance.entity.FinancialAccount;
import com.stTheresaSystem.finance.entity.Fund;

import java.util.UUID;

public final class ExpenseMapper {

    private ExpenseMapper() {}

    public static Expense toEntity(
            ExpenseRequest request,
            Fund fund,
            FinancialAccount account
    ) {
        Expense entity = new Expense();

        updateEntity(entity, request, fund, account);

        return entity;
    }

    public static void updateEntity(
            Expense entity,
            ExpenseRequest request,
            Fund fund,
            FinancialAccount account
    ) {
        entity.setTitle(request.title());
        entity.setAmount(request.amount());
        entity.setFund(fund);
        entity.setAccount(account);
        entity.setExpenseDate(request.expenseDate());
        entity.setDescription(request.description());

        // Approval, payment status, approver and payment details
        // are controlled by the financial service.
    }

    public static ExpenseResponse toResponse(Expense entity) {
        UUID approvedBy = null;

        if (entity.getApprovedBy() != null
                && !entity.getApprovedBy().isBlank()) {
            try {
                approvedBy = UUID.fromString(entity.getApprovedBy());
            } catch (IllegalArgumentException ignored) {
                // Do not expose an invalid UUID value.
            }
        }

        return new ExpenseResponse(
                entity.getId(),
                entity.getTitle(),
                entity.getAmount(),
                entity.getFund().getId(),
                entity.getFund().getName(),
                entity.getAccount().getId(),
                entity.getAccount().getName(),
                entity.getExpenseDate(),
                entity.getDescription(),
                entity.getStatus(),
                approvedBy,
                entity.getPaidDate(),
                entity.getPaymentReference()
        );
    }
}
