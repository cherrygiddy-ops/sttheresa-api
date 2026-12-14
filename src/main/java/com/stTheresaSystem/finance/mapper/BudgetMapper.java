package com.stTheresaSystem.finance.mapper;

import com.stTheresaSystem.finance.dto.BudgetRequest;
import com.stTheresaSystem.finance.dto.BudgetResponse;
import com.stTheresaSystem.finance.entity.Budget;

public final class BudgetMapper {

    private BudgetMapper() {}

    public static Budget toEntity(BudgetRequest request) {
        Budget entity = new Budget();
        updateEntity(entity, request);
        return entity;
    }

    public static void updateEntity(Budget entity, BudgetRequest request) {
        entity.setBudgetCode(request.budgetCode());
        entity.setName(request.name());
        entity.setStartDate(request.startDate());
        entity.setEndDate(request.endDate());
        entity.setDescription(request.description());
    }

    public static BudgetResponse toResponse(Budget entity) {
        return new BudgetResponse(
                entity.getId(),
                entity.getBudgetCode(),
                entity.getName(),
                entity.getStartDate(),
                entity.getEndDate(),
                entity.getStatus(),
                entity.getDescription(),
                entity.isActive()
        );
    }
}