package com.stTheresaSystem.finance.mapper;

import com.stTheresaSystem.finance.dto.ReceiptRequest;
import com.stTheresaSystem.finance.dto.ReceiptResponse;
import com.stTheresaSystem.finance.entity.FinancialTransaction;
import com.stTheresaSystem.finance.entity.Receipt;

import java.time.LocalDateTime;

public final class ReceiptMapper {

    private ReceiptMapper() {}

    public static Receipt toEntity(
            ReceiptRequest request,
            FinancialTransaction transaction
    ) {
        Receipt entity = new Receipt();

        updateEntity(entity, request, transaction);

        return entity;
    }

    public static void updateEntity(
            Receipt entity,
            ReceiptRequest request,
            FinancialTransaction transaction
    ) {
        entity.setReceiptNumber(request.receiptNumber());
        entity.setTransaction(transaction);
        entity.setIssuedBy(request.issuedBy());
        entity.setRemarks(request.remarks());

        // Issuance time is assigned by the service.
        // Existing issuedAt must not be overwritten on update.
    }

    public static ReceiptResponse toResponse(Receipt entity) {
        FinancialTransaction transaction = entity.getTransaction();

        return new ReceiptResponse(
                entity.getId(),
                entity.getReceiptNumber(),
                transaction.getId(),
                transaction.getReference(),
                transaction.getAmount(),
                entity.getIssuedAt(),
                entity.getIssuedBy(),
                entity.getRemarks()
        );
    }
}
