package com.stTheresaSystem.finance.mapper;

import com.stTheresaSystem.finance.dto.MemberFinancialRecordRequest;
import com.stTheresaSystem.finance.dto.MemberFinancialRecordResponse;
import com.stTheresaSystem.finance.entity.MemberFinancialRecord;
import com.stTheresaSystem.membership.entity.Member;

public final class MemberFinancialRecordMapper {

    private MemberFinancialRecordMapper() {}

    public static MemberFinancialRecord toEntity(
            MemberFinancialRecordRequest request,
            Member member
    ) {
        MemberFinancialRecord record = new MemberFinancialRecord();

        record.setMember(member);
        record.setContributionType(request.contributionType());
        record.setAmount(request.amount());
        record.setPaymentDate(request.paymentDate());
        record.setPaymentMethod(request.paymentMethod());
        record.setReference(request.reference());
        record.setDescription(request.description());

        return record;
    }

    public static MemberFinancialRecordResponse toResponse(
            MemberFinancialRecord record
    ) {
        return new MemberFinancialRecordResponse(
                record.getId(),
                record.getMember().getId(),
                record.getMember().getNationalId(),
                record.getMember().getFullName(),
                record.getContributionType(),
                record.getAmount(),
                record.getPaymentDate(),
                record.getPaymentMethod(),
                record.getReference(),
                record.getDescription()
        );
    }
}