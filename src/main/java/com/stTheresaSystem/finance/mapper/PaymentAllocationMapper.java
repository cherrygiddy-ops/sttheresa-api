package com.stTheresaSystem.finance.mapper;

import com.stTheresaSystem.finance.dto.PaymentAllocationRequest;
import com.stTheresaSystem.finance.dto.PaymentAllocationResponse;
import com.stTheresaSystem.finance.entity.Contribution;
import com.stTheresaSystem.finance.entity.FinancialTransaction;
import com.stTheresaSystem.finance.entity.PaymentAllocation;

public final class PaymentAllocationMapper {

    private PaymentAllocationMapper() {}

    public static PaymentAllocation toEntity(
            PaymentAllocationRequest request,
            FinancialTransaction transaction,
            Contribution contribution
    ) {
        PaymentAllocation entity = new PaymentAllocation();

        updateEntity(entity, request, transaction, contribution);

        return entity;
    }

    public static void updateEntity(
            PaymentAllocation entity,
            PaymentAllocationRequest request,
            FinancialTransaction transaction,
            Contribution contribution
    ) {
        entity.setTransaction(transaction);
        entity.setContribution(contribution);
        entity.setAllocatedAmount(request.allocatedAmount());
    }

    public static PaymentAllocationResponse toResponse(
            PaymentAllocation entity
    ) {
        return new PaymentAllocationResponse(
                entity.getId(),
                entity.getTransaction().getId(),
                entity.getTransaction().getReference(),
                entity.getContribution().getId(),
                entity.getAllocatedAmount()
        );
    }
}
