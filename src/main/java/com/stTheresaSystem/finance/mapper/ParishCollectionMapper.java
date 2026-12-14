package com.stTheresaSystem.finance.mapper;

import com.stTheresaSystem.finance.dto.ParishCollectionRequest;
import com.stTheresaSystem.finance.dto.ParishCollectionResponse;
import com.stTheresaSystem.finance.entity.FinancialAccount;
import com.stTheresaSystem.finance.entity.Fund;
import com.stTheresaSystem.finance.entity.ParishCollection;
import com.stTheresaSystem.organization.entity.Parish;

public final class ParishCollectionMapper {

    private ParishCollectionMapper() {}

    public static ParishCollection toEntity(
            ParishCollectionRequest request,
            Parish parish,
            Fund fund,
            FinancialAccount account
    ) {
        ParishCollection entity = new ParishCollection();

        updateEntity(entity, request, parish, fund, account);

        return entity;
    }

    public static void updateEntity(
            ParishCollection entity,
            ParishCollectionRequest request,
            Parish parish,
            Fund fund,
            FinancialAccount account
    ) {
        entity.setParish(parish);
        entity.setCollectionType(request.collectionType());
        entity.setCollectionDate(request.collectionDate());
        entity.setFund(fund);
        entity.setAccount(account);

        // The service must calculate totalAmount from collection entries.
        entity.setTotalAmount(request.totalAmount());

        entity.setDescription(request.description());
    }

    public static ParishCollectionResponse toResponse(
            ParishCollection entity
    ) {
        return new ParishCollectionResponse(
                entity.getId(),
                entity.getParish().getId(),
                entity.getParish().getName(),
                entity.getCollectionType(),
                entity.getCollectionDate(),
                entity.getFund().getId(),
                entity.getFund().getName(),
                entity.getAccount().getId(),
                entity.getAccount().getName(),
                entity.getTotalAmount(),
                entity.getDescription()
        );
    }
}
