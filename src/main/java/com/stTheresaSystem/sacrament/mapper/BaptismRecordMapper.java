package com.stTheresaSystem.sacrament.mapper;

import com.stTheresaSystem.membership.entity.Member;
import com.stTheresaSystem.organization.entity.Parish;
import com.stTheresaSystem.sacrament.dto.BaptismRecordRequest;
import com.stTheresaSystem.sacrament.dto.BaptismRecordResponse;
import com.stTheresaSystem.sacrament.entity.BaptismRecord;

public class BaptismRecordMapper {

    private BaptismRecordMapper() {
    }

    public static BaptismRecord toEntity(
        BaptismRecordRequest request,
        Member member,
        Parish parish
    ) {
        BaptismRecord entity = new BaptismRecord();
        updateEntity(entity, request, member, parish);
        return entity;
    }

    public static void updateEntity(
        BaptismRecord entity,
        BaptismRecordRequest request,
        Member member,
        Parish parish
    ) {
        entity.setMember(member);
        entity.setParish(parish);
        entity.setBaptismDate(request.baptismDate());
        entity.setBaptismChurch(request.baptismChurch());
        entity.setMinisterName(request.ministerName());
        entity.setFatherName(request.fatherName());
        entity.setMotherName(request.motherName());
        entity.setGodfatherName(request.godfatherName());
        entity.setGodmotherName(request.godmotherName());
        entity.setRegisterNumber(request.registerNumber());
        entity.setRemarks(request.remarks());
    }

    public static BaptismRecordResponse toResponse(BaptismRecord entity) {
        return new BaptismRecordResponse(
            entity.getId(),
            entity.getMember().getId(),
            entity.getMember().getFullName(),
            entity.getParish().getId(),
            entity.getParish().getName(),
            entity.getBaptismDate(),
            entity.getBaptismChurch(),
            entity.getMinisterName(),
            entity.getFatherName(),
            entity.getMotherName(),
            entity.getGodfatherName(),
            entity.getGodmotherName(),
            entity.getRegisterNumber(),
            entity.getRemarks()
        );
    }
}
