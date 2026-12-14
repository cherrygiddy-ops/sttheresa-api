package com.stTheresaSystem.membership.service;

import com.stTheresaSystem.common.service.AbstractCrudService;
import com.stTheresaSystem.membership.dto.MemberRequest;
import com.stTheresaSystem.membership.entity.Member;
import com.stTheresaSystem.membership.mapper.MemberMapper;
import com.stTheresaSystem.membership.repository.MemberRepository;
import com.stTheresaSystem.organization.entity.SubParish;
import com.stTheresaSystem.organization.entity.SmallChristianCommunity;
import com.stTheresaSystem.organization.repository.SubParishRepository;
import com.stTheresaSystem.organization.repository.SmallChristianCommunityRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class MemberService extends AbstractCrudService<Member> {

    private final MemberRepository memberRepository;
    private final SubParishRepository subParishRepository;
    private final SmallChristianCommunityRepository communityRepository;

    public MemberService(
        MemberRepository memberRepository,
        SubParishRepository subParishRepository,
        SmallChristianCommunityRepository communityRepository
    ) {
        super(memberRepository);
        this.memberRepository = memberRepository;
        this.subParishRepository = subParishRepository;
        this.communityRepository = communityRepository;
    }

    @Transactional(readOnly = true)
    public List<Member> findAllWithDetails() {
        return memberRepository.findAllWithDetails();
    }

    @Transactional(readOnly = true)
    public Member findByIdWithDetails(UUID id) {
        return memberRepository.findByIdWithDetails(id)
            .orElseThrow(() -> new IllegalArgumentException("Member not found."));
    }

    @Transactional
    public Member create(MemberRequest request) {
        if (memberRepository.existsByNationalId(request.nationalId())) {
            throw new IllegalArgumentException("National ID is already registered.");
        }

        SubParish subParish = subParishRepository.findById(request.subParishId())
            .orElseThrow(() -> new IllegalArgumentException("Sub-Parish not found."));

        SmallChristianCommunity community = communityRepository.findById(
            request.smallChristianCommunityId()
        ).orElseThrow(() -> new IllegalArgumentException("SCC not found."));

        if (!community.getSubParish().getId().equals(subParish.getId())) {
            throw new IllegalArgumentException(
                "Selected SCC does not belong to the selected Sub-Parish."
            );
        }

        Member member = MemberMapper.toEntity(request, subParish, community);
        return memberRepository.save(member);
    }

    @Transactional
    public Member update(UUID id, MemberRequest request) {
        Member member = memberRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Member not found."));

        if (!member.getNationalId().equals(request.nationalId())
            && memberRepository.existsByNationalId(request.nationalId())) {
            throw new IllegalArgumentException("National ID is already registered.");
        }

        SubParish subParish = subParishRepository.findById(request.subParishId())
            .orElseThrow(() -> new IllegalArgumentException("Sub-Parish not found."));

        SmallChristianCommunity community = communityRepository.findById(
            request.smallChristianCommunityId()
        ).orElseThrow(() -> new IllegalArgumentException("SCC not found."));

        if (!community.getSubParish().getId().equals(subParish.getId())) {
            throw new IllegalArgumentException(
                "Selected SCC does not belong to the selected Sub-Parish."
            );
        }

        MemberMapper.updateEntity(member, request, subParish, community);
        return memberRepository.save(member);
    }
}
