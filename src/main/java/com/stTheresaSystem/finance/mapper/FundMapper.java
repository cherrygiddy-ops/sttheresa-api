package com.stTheresaSystem.finance.mapper;

import com.stTheresaSystem.finance.dto.FundRequest;
import com.stTheresaSystem.finance.dto.FundResponse;
import com.stTheresaSystem.finance.entity.FinancialCategory;
import com.stTheresaSystem.finance.entity.Fund;

public final class FundMapper {

    private FundMapper() {}

    public static Fund toEntity(
            FundRequest request,
            FinancialCategory financialCategory
    ) {
        Fund entity = new Fund();
        updateEntity(entity, request, financialCategory);
        return entity;
    }

    public static void updateEntity(
            Fund entity,
            FundRequest request,
            FinancialCategory financialCategory
    ) {
        entity.setName(request.name());
        entity.setCode(request.code());
        entity.setFinancialCategory(financialCategory);
        entity.setRestricted(request.restricted());
        entity.setDescription(request.description());
    }

    public static FundResponse toResponse(Fund entity) {
        return new FundResponse(
                entity.getId(),
                entity.getName(),
                entity.getCode(),
                entity.getFinancialCategory().getId(),
                entity.getFinancialCategory().getName(),
                entity.isRestricted(),
                entity.getDescription(),
                entity.isActive()
        );
    }
}
