package com.stTheresaSystem.finance.mapper;

import com.stTheresaSystem.finance.dto.FundTransferRequest;
import com.stTheresaSystem.finance.dto.FundTransferResponse;
import com.stTheresaSystem.finance.entity.FinancialAccount;
import com.stTheresaSystem.finance.entity.Fund;
import com.stTheresaSystem.finance.entity.FundTransfer;

public final class FundTransferMapper {

    private FundTransferMapper() {}

    public static FundTransfer toEntity(
            FundTransferRequest request,
            FinancialAccount sourceAccount,
            FinancialAccount destinationAccount,
            Fund fund
    ) {
        FundTransfer entity = new FundTransfer();

        updateEntity(
                entity,
                request,
                sourceAccount,
                destinationAccount,
                fund
        );

        return entity;
    }

    public static void updateEntity(
            FundTransfer entity,
            FundTransferRequest request,
            FinancialAccount sourceAccount,
            FinancialAccount destinationAccount,
            Fund fund
    ) {
        entity.setReference(request.reference());
        entity.setSourceAccount(sourceAccount);
        entity.setDestinationAccount(destinationAccount);
        entity.setFund(fund);
        entity.setAmount(request.amount());
        entity.setTransferDate(request.transferDate());
        entity.setDescription(request.description());

        // Transfer status and related transaction ID are service-managed.
    }

    public static FundTransferResponse toResponse(FundTransfer entity) {
        return new FundTransferResponse(
                entity.getId(),
                entity.getReference(),
                entity.getSourceAccount().getId(),
                entity.getSourceAccount().getName(),
                entity.getDestinationAccount().getId(),
                entity.getDestinationAccount().getName(),
                entity.getFund().getId(),
                entity.getFund().getName(),
                entity.getAmount(),
                entity.getTransferDate(),
                entity.getStatus(),
                entity.getRelatedTransactionId(),
                entity.getDescription()
        );
    }
}
