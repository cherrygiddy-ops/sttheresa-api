package com.stTheresaSystem.sacrament.mapper;

import com.stTheresaSystem.membership.entity.Member;
import com.stTheresaSystem.organization.entity.Parish;
import com.stTheresaSystem.sacrament.dto.ReconciliationRecordRequest;
import com.stTheresaSystem.sacrament.dto.ReconciliationRecordResponse;
import com.stTheresaSystem.sacrament.entity.ReconciliationRecord;

public class ReconciliationRecordMapper {

    private ReconciliationRecordMapper() {
    }

    public static ReconciliationRecord toEntity(
        ReconciliationRecordRequest request,
        Member member,
        Parish parish
    ) {
        ReconciliationRecord entity = new ReconciliationRecord();
        updateEntity(entity, request, member, parish);
        return entity;
    }

    public static void updateEntity(
        ReconciliationRecord entity,
        ReconciliationRecordRequest request,
        Member member,
        Parish parish
    ) {
        entity.setMember(member);
        entity.setParish(parish);
        entity.setCelebrationDate(request.celebrationDate());
        entity.setMinisterName(request.ministerName());
        entity.setRemarks(request.remarks());
    }

    public static ReconciliationRecordResponse toResponse(
        ReconciliationRecord entity
    ) {
        return new ReconciliationRecordResponse(
            entity.getId(),
            entity.getMember().getId(),
            entity.getParish().getId(),
            entity.getCelebrationDate()
        );
    }
}
