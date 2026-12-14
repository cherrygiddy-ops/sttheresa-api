package com.stTheresaSystem.finance.mapper;

import com.stTheresaSystem.finance.dto.BudgetLineRequest;
import com.stTheresaSystem.finance.dto.BudgetLineResponse;
import com.stTheresaSystem.finance.entity.Budget;
import com.stTheresaSystem.finance.entity.BudgetLine;
import com.stTheresaSystem.finance.entity.Fund;

public final class BudgetLineMapper {

    private BudgetLineMapper() {}

    public static BudgetLine toEntity(
            BudgetLineRequest request,
            Budget budget,
            Fund fund
    ) {
        BudgetLine entity = new BudgetLine();
        updateEntity(entity, request, budget, fund);
        return entity;
    }

    public static void updateEntity(
            BudgetLine entity,
            BudgetLineRequest request,
            Budget budget,
            Fund fund
    ) {
        entity.setBudget(budget);
        entity.setFund(fund);
        entity.setAllocatedAmount(request.allocatedAmount());
        entity.setDescription(request.description());
    }

    public static BudgetLineResponse toResponse(BudgetLine entity) {
        return new BudgetLineResponse(
                entity.getId(),
                entity.getBudget().getId(),
                entity.getFund().getId(),
                entity.getFund().getName(),
                entity.getAllocatedAmount(),
                entity.getDescription()
        );
    }
}
