package com.stTheresaSystem.finance.mapper;

import com.stTheresaSystem.finance.dto.RemittanceRequest;
import com.stTheresaSystem.finance.dto.RemittanceResponse;
import com.stTheresaSystem.finance.entity.Remittance;
import com.stTheresaSystem.organization.entity.SmallChristianCommunity;
import com.stTheresaSystem.organization.entity.SubParish;

import java.math.BigDecimal;
import java.util.UUID;

public final class RemittanceMapper {

    private RemittanceMapper() {}

    public static Remittance toEntity(
            RemittanceRequest request,
            SubParish subParish,
            SmallChristianCommunity smallChristianCommunity
    ) {
        Remittance entity = new Remittance();

        updateEntity(
                entity,
                request,
                subParish,
                smallChristianCommunity
        );

        return entity;
    }

    public static void updateEntity(
            Remittance entity,
            RemittanceRequest request,
            SubParish subParish,
            SmallChristianCommunity smallChristianCommunity
    ) {
        entity.setSubParish(subParish);
        entity.setSmallChristianCommunity(smallChristianCommunity);
        entity.setRemittanceDate(request.remittanceDate());
        entity.setDeclaredAmount(request.declaredAmount());
        entity.setDescription(request.description());

        // Received amount, status and receivedBy are service-managed.
    }

    public static RemittanceResponse toResponse(Remittance entity) {
        UUID receivedBy = null;

        if (entity.getReceivedBy() != null
                && !entity.getReceivedBy().isBlank()) {
            try {
                receivedBy = UUID.fromString(entity.getReceivedBy());
            } catch (IllegalArgumentException ignored) {
                // Do not expose an invalid UUID value.
            }
        }

        return new RemittanceResponse(
                entity.getId(),
                entity.getSubParish() != null
                        ? entity.getSubParish().getId()
                        : null,
                entity.getSubParish() != null
                        ? entity.getSubParish().getName()
                        : null,
                entity.getSmallChristianCommunity() != null
                        ? entity.getSmallChristianCommunity().getId()
                        : null,
                entity.getSmallChristianCommunity() != null
                        ? entity.getSmallChristianCommunity().getName()
                        : null,
                entity.getRemittanceDate(),
                entity.getDeclaredAmount(),
                entity.getReceivedAmount() != null
                        ? entity.getReceivedAmount()
                        : BigDecimal.ZERO,
                entity.getStatus(),
                receivedBy,
                entity.getDescription()
        );
    }
}
