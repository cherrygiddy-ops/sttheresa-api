package com.stTheresaSystem.finance.mapper;

import com.stTheresaSystem.finance.dto.RemittanceEntryRequest;
import com.stTheresaSystem.finance.dto.RemittanceEntryResponse;
import com.stTheresaSystem.finance.entity.Fund;
import com.stTheresaSystem.finance.entity.Remittance;
import com.stTheresaSystem.finance.entity.RemittanceEntry;

import java.math.BigDecimal;

public final class RemittanceEntryMapper {

    private RemittanceEntryMapper() {}

    public static RemittanceEntry toEntity(
            RemittanceEntryRequest request,
            Remittance remittance,
            Fund fund
    ) {
        RemittanceEntry entity = new RemittanceEntry();

        updateEntity(entity, request, remittance, fund);

        return entity;
    }

    public static void updateEntity(
            RemittanceEntry entity,
            RemittanceEntryRequest request,
            Remittance remittance,
            Fund fund
    ) {
        entity.setRemittance(remittance);
        entity.setFund(fund);
        entity.setDeclaredAmount(request.declaredAmount());

        // Received amount is updated only through remittance receiving.
    }

    public static RemittanceEntryResponse toResponse(
            RemittanceEntry entity
    ) {
        return new RemittanceEntryResponse(
                entity.getId(),
                entity.getRemittance().getId(),
                entity.getFund().getId(),
                entity.getFund().getName(),
                entity.getDeclaredAmount(),
                entity.getReceivedAmount() != null
                        ? entity.getReceivedAmount()
                        : BigDecimal.ZERO
        );
    }
}
