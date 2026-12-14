package com.stTheresaSystem.finance.mapper;

import com.stTheresaSystem.finance.dto.FinancialAccountRequest;
import com.stTheresaSystem.finance.dto.FinancialAccountResponse;
import com.stTheresaSystem.finance.entity.FinancialAccount;

public final class FinancialAccountMapper {

    private FinancialAccountMapper() {}

    public static FinancialAccount toEntity(FinancialAccountRequest request) {
        FinancialAccount entity = new FinancialAccount();
        updateEntity(entity, request);
        return entity;
    }

    public static void updateEntity(
            FinancialAccount entity,
            FinancialAccountRequest request
    ) {
        entity.setName(request.name());
        entity.setType(request.accountType());
        entity.setInstitution(request.institution());
        entity.setAccountNumber(request.accountNumber());
        entity.setPhoneNumber(request.phoneNumber());
        entity.setCurrency(request.currency());
    }

    public static FinancialAccountResponse toResponse(FinancialAccount entity) {
        return new FinancialAccountResponse(
                entity.getId(),
                entity.getName(),
                entity.getType(),
                entity.getInstitution(),
                entity.getAccountNumber(),
                entity.getPhoneNumber(),
                entity.getCurrency(),
                entity.isActive()
        );
    }
}
