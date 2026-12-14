package com.stTheresaSystem.membership.mapper;

import com.stTheresaSystem.membership.dto.FamilyMemberRequest;
import com.stTheresaSystem.membership.dto.FamilyMemberResponse;
import com.stTheresaSystem.membership.entity.Family;
import com.stTheresaSystem.membership.entity.FamilyMember;
import com.stTheresaSystem.membership.entity.Member;

public class FamilyMemberMapper {

    private FamilyMemberMapper() {
    }

    public static FamilyMember toEntity(
        FamilyMemberRequest request,
        Family family,
        Member member
    ) {
        FamilyMember entity = new FamilyMember();
        updateEntity(entity, request, family, member);
        return entity;
    }

    public static void updateEntity(
        FamilyMember entity,
        FamilyMemberRequest request,
        Family family,
        Member member
    ) {
        entity.setFamily(family);
        entity.setMember(member);
        entity.setRelationship(request.relationship());
        entity.setJoinedDate(request.joinedDate());
        entity.setLeftDate(request.leftDate());
        entity.setCurrent(request.current());
    }

    public static FamilyMemberResponse toResponse(FamilyMember entity) {
        return new FamilyMemberResponse(
            entity.getId(),
            entity.getFamily().getId(),
            entity.getFamily().getFamilyName(),
            entity.getMember().getId(),
            entity.getMember().getFullName(),
            entity.getRelationship(),
            entity.getJoinedDate(),
            entity.getLeftDate(),
            entity.isCurrent()
        );
    }
}
