package com.stTheresaSystem.sacrament.mapper;

import com.stTheresaSystem.membership.entity.Member;
import com.stTheresaSystem.organization.entity.Parish;
import com.stTheresaSystem.sacrament.dto.ConfirmationRecordRequest;
import com.stTheresaSystem.sacrament.dto.ConfirmationRecordResponse;
import com.stTheresaSystem.sacrament.entity.ConfirmationRecord;

public class ConfirmationRecordMapper {

    private ConfirmationRecordMapper() {
    }

    public static ConfirmationRecord toEntity(
        ConfirmationRecordRequest request,
        Member member,
        Parish parish
    ) {
        ConfirmationRecord entity = new ConfirmationRecord();
        updateEntity(entity, request, member, parish);
        return entity;
    }

    public static void updateEntity(
        ConfirmationRecord entity,
        ConfirmationRecordRequest request,
        Member member,
        Parish parish
    ) {
        entity.setMember(member);
        entity.setParish(parish);
        entity.setConfirmationDate(request.confirmationDate());
        entity.setChurch(request.church());
        entity.setBishopName(request.bishopName());
        entity.setSponsorName(request.sponsorName());
        entity.setRegisterNumber(request.registerNumber());
        entity.setRemarks(request.remarks());
    }

    public static ConfirmationRecordResponse toResponse(
        ConfirmationRecord entity
    ) {
        return new ConfirmationRecordResponse(
            entity.getId(),
            entity.getMember().getId(),
            entity.getMember().getFullName(),
            entity.getParish().getId(),
            entity.getParish().getName(),
            entity.getConfirmationDate(),
            entity.getChurch(),
            entity.getBishopName(),
            entity.getSponsorName(),
            entity.getRegisterNumber(),
            entity.getRemarks()
        );
    }
}
