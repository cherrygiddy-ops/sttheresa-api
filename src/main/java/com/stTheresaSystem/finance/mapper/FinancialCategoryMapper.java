package com.stTheresaSystem.finance.mapper;

import com.stTheresaSystem.finance.dto.FinancialCategoryRequest;
import com.stTheresaSystem.finance.dto.FinancialCategoryResponse;
import com.stTheresaSystem.finance.entity.FinancialCategory;

public final class FinancialCategoryMapper {

    private FinancialCategoryMapper() {}

    public static FinancialCategory toEntity(FinancialCategoryRequest request) {
        FinancialCategory entity = new FinancialCategory();
        updateEntity(entity, request);
        return entity;
    }

    public static void updateEntity(
            FinancialCategory entity,
            FinancialCategoryRequest request
    ) {
        entity.setName(request.name());
        entity.setCode(request.code());
        entity.setType(request.categoryType());
        entity.setPercentage(request.percentage());
        entity.setDescription(request.description());
    }

    public static FinancialCategoryResponse toResponse(FinancialCategory entity) {
        return new FinancialCategoryResponse(
                entity.getId(),
                entity.getName(),
                entity.getCode(),
                entity.getType(),
                entity.getPercentage(),
                entity.getDescription(),
                entity.isActive()
        );
    }
}
