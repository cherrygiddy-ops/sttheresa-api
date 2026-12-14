package com.stTheresaSystem.sacrament.mapper;

import com.stTheresaSystem.membership.entity.Member;
import com.stTheresaSystem.organization.entity.Parish;
import com.stTheresaSystem.sacrament.dto.FirstCommunionRecordRequest;
import com.stTheresaSystem.sacrament.dto.FirstCommunionRecordResponse;
import com.stTheresaSystem.sacrament.entity.FirstCommunionRecord;

public class FirstCommunionRecordMapper {

    private FirstCommunionRecordMapper() {
    }

    public static FirstCommunionRecord toEntity(
        FirstCommunionRecordRequest request,
        Member member,
        Parish parish
    ) {
        FirstCommunionRecord entity = new FirstCommunionRecord();
        updateEntity(entity, request, member, parish);
        return entity;
    }

    public static void updateEntity(
        FirstCommunionRecord entity,
        FirstCommunionRecordRequest request,
        Member member,
        Parish parish
    ) {
        entity.setMember(member);
        entity.setParish(parish);
        entity.setCommunionDate(request.communionDate());
        entity.setChurch(request.church());
        entity.setMinisterName(request.ministerName());
        entity.setRegisterNumber(request.registerNumber());
        entity.setRemarks(request.remarks());
    }

    public static FirstCommunionRecordResponse toResponse(
        FirstCommunionRecord entity
    ) {
        return new FirstCommunionRecordResponse(
            entity.getId(),
            entity.getMember().getId(),
            entity.getMember().getFullName(),
            entity.getParish().getId(),
            entity.getParish().getName(),
            entity.getCommunionDate(),
            entity.getChurch(),
            entity.getMinisterName(),
            entity.getRegisterNumber(),
            entity.getRemarks()
        );
    }
}
