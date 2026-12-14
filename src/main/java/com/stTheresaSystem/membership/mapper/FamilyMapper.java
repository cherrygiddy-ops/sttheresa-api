package com.stTheresaSystem.membership.mapper;

import com.stTheresaSystem.membership.dto.FamilyRequest;
import com.stTheresaSystem.membership.dto.FamilyResponse;
import com.stTheresaSystem.membership.entity.Family;
import com.stTheresaSystem.membership.entity.Member;
import com.stTheresaSystem.organization.entity.Village;

public class FamilyMapper {

    private FamilyMapper() {
    }

    public static Family toEntity(
        FamilyRequest request,
        Village village,
        Member householdHead
    ) {
        Family entity = new Family();
        updateEntity(entity, request, village, householdHead);
        return entity;
    }

    public static void updateEntity(
        Family entity,
        FamilyRequest request,
        Village village,
        Member householdHead
    ) {
        entity.setFamilyNumber(request.familyNumber());
        entity.setFamilyName(request.familyName());
        entity.setVillage(village);
        entity.setAddress(request.address());
        entity.setPhoneNumber(request.phoneNumber());
        entity.setNotes(request.notes());
        entity.setHouseholdHead(householdHead);
    }

    public static FamilyResponse toResponse(Family entity) {
        Member head = entity.getHouseholdHead();

        return new FamilyResponse(
            entity.getId(),
            entity.getFamilyNumber(),
            entity.getFamilyName(),
            entity.getVillage().getId(),
            entity.getVillage().getName(),
            entity.getAddress(),
            entity.getPhoneNumber(),
            entity.getNotes(),
            head != null ? head.getId() : null,
            head != null
                ? head.getFullName()
                : null,
            entity.isActive()
        );
    }
}
