package com.stTheresaSystem.finance.mapper;

import com.stTheresaSystem.finance.dto.LedgerAccountRequest;
import com.stTheresaSystem.finance.dto.LedgerAccountResponse;
import com.stTheresaSystem.finance.entity.LedgerAccount;

public final class LedgerAccountMapper {

    private LedgerAccountMapper() {}

    public static LedgerAccount toEntity(
            LedgerAccountRequest request,
            LedgerAccount parentAccount
    ) {
        LedgerAccount entity = new LedgerAccount();
        updateEntity(entity, request, parentAccount);
        return entity;
    }

    public static void updateEntity(
            LedgerAccount entity,
            LedgerAccountRequest request,
            LedgerAccount parentAccount
    ) {
        entity.setAccountCode(request.accountCode());
        entity.setAccountName(request.accountName());
        entity.setAccountClass(request.accountClass());
        entity.setParentAccount(parentAccount);
        entity.setDescription(request.description());
    }

    public static LedgerAccountResponse toResponse(LedgerAccount entity) {
        return new LedgerAccountResponse(
                entity.getId(),
                entity.getAccountCode(),
                entity.getAccountName(),
                entity.getAccountClass(),
                entity.getParentAccount() != null
                        ? entity.getParentAccount().getId()
                        : null,
                entity.getParentAccount() != null
                        ? entity.getParentAccount().getAccountName()
                        : null,
                entity.isSystemAccount(),
                entity.getDescription(),
                entity.isActive()
        );
    }
}