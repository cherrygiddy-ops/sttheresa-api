package com.stTheresaSystem.finance.mapper;

import com.stTheresaSystem.finance.dto.FinancialPeriodRequest;
import com.stTheresaSystem.finance.dto.FinancialPeriodResponse;
import com.stTheresaSystem.finance.entity.FinancialPeriod;

public final class FinancialPeriodMapper {

    private FinancialPeriodMapper() {}

    public static FinancialPeriod toEntity(FinancialPeriodRequest request) {
        FinancialPeriod entity = new FinancialPeriod();
        updateEntity(entity, request);
        return entity;
    }

    public static void updateEntity(
            FinancialPeriod entity,
            FinancialPeriodRequest request
    ) {
        entity.setName(request.name());
        entity.setStartDate(request.startDate());
        entity.setEndDate(request.endDate());
    }

    public static FinancialPeriodResponse toResponse(FinancialPeriod entity) {
        return new FinancialPeriodResponse(
                entity.getId(),
                entity.getName(),
                entity.getStartDate(),
                entity.getEndDate(),
                entity.isClosed(),
                entity.isActive()
        );
    }
}
