package com.stTheresaSystem.membership.mapper;

import com.stTheresaSystem.membership.dto.MemberRequest;
import com.stTheresaSystem.membership.dto.MemberResponse;
import com.stTheresaSystem.membership.entity.Member;
import com.stTheresaSystem.organization.entity.SubParish;
import com.stTheresaSystem.organization.entity.SmallChristianCommunity;

public class MemberMapper {

    private MemberMapper() {}

    public static Member toEntity(
        MemberRequest request,
        SubParish subParish,
        SmallChristianCommunity community
    ) {
        Member member = new Member();
        updateEntity(member, request, subParish, community);
        return member;
    }

    public static void updateEntity(
        Member member,
        MemberRequest request,
        SubParish subParish,
        SmallChristianCommunity community
    ) {
        member.setNationalId(request.nationalId());
        member.setFullName(request.fullName());
        member.setPhoneNumber(request.phoneNumber());
        member.setSubParish(subParish);
        member.setSmallChristianCommunity(community);
    }

    public static MemberResponse toResponse(Member member) {
        return new MemberResponse(
            member.getId(),
            member.getNationalId(),
            member.getFullName(),
            member.getPhoneNumber(),
            member.getSubParish().getId(),
            member.getSubParish().getName(),
            member.getSmallChristianCommunity().getId(),
            member.getSmallChristianCommunity().getName()
        );
    }
}
