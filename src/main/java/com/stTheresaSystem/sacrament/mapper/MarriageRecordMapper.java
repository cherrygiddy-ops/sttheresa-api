package com.stTheresaSystem.sacrament.mapper;

import com.stTheresaSystem.membership.entity.Member;
import com.stTheresaSystem.organization.entity.Parish;
import com.stTheresaSystem.sacrament.dto.MarriageRecordRequest;
import com.stTheresaSystem.sacrament.dto.MarriageRecordResponse;
import com.stTheresaSystem.sacrament.entity.MarriageRecord;

public class MarriageRecordMapper {

    private MarriageRecordMapper() {
    }

    public static MarriageRecord toEntity(
        MarriageRecordRequest request,
        Member husband,
        Member wife,
        Parish parish
    ) {
        MarriageRecord entity = new MarriageRecord();
        updateEntity(entity, request, husband, wife, parish);
        return entity;
    }

    public static void updateEntity(
        MarriageRecord entity,
        MarriageRecordRequest request,
        Member husband,
        Member wife,
        Parish parish
    ) {
        entity.setHusband(husband);
        entity.setWife(wife);
        entity.setParish(parish);
        entity.setMarriageDate(request.marriageDate());
        entity.setChurch(request.church());
        entity.setOfficiatingMinister(request.officiatingMinister());
        entity.setRegisterNumber(request.registerNumber());
        entity.setRemarks(request.remarks());
    }

    public static MarriageRecordResponse toResponse(MarriageRecord entity) {
        return new MarriageRecordResponse(
            entity.getId(),
            entity.getHusband().getId(),
            entity.getHusband().getFullName(),
            entity.getWife().getId(),
            entity.getWife().getFullName(),
            entity.getParish().getId(),
            entity.getParish().getName(),
            entity.getMarriageDate(),
            entity.getChurch(),
            entity.getOfficiatingMinister(),
            entity.getRegisterNumber(),
            entity.getRemarks()
        );
    }
}
