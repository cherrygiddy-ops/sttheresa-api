package com.stTheresaSystem.membership.controller;

import com.stTheresaSystem.membership.dto.FamilyMemberRequest;
import com.stTheresaSystem.membership.dto.FamilyMemberResponse;
import com.stTheresaSystem.membership.entity.Family;
import com.stTheresaSystem.membership.entity.FamilyMember;
import com.stTheresaSystem.membership.entity.Member;
import com.stTheresaSystem.membership.mapper.FamilyMemberMapper;
import com.stTheresaSystem.membership.service.FamilyMemberService;
import com.stTheresaSystem.membership.service.FamilyService;
import com.stTheresaSystem.membership.service.MemberService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/membership/family-members")
public class FamilyMemberController {

    private final FamilyMemberService familyMemberService;
    private final FamilyService familyService;
    private final MemberService memberService;

    public FamilyMemberController(
        FamilyMemberService familyMemberService,
        FamilyService familyService,
        MemberService memberService
    ) {
        this.familyMemberService = familyMemberService;
        this.familyService = familyService;
        this.memberService = memberService;
    }

    @GetMapping
    public ResponseEntity<List<FamilyMemberResponse>> findAll() {
        List<FamilyMemberResponse> familyMembers =
            familyMemberService.findAll()
                .stream()
                .map(FamilyMemberMapper::toResponse)
                .toList();

        return ResponseEntity.ok(familyMembers);
    }

    @GetMapping("/{id}")
    public ResponseEntity<FamilyMemberResponse> findById(
        @PathVariable UUID id
    ) {
        FamilyMember familyMember = familyMemberService.findById(id);

        return ResponseEntity.ok(
            FamilyMemberMapper.toResponse(familyMember)
        );
    }

    @PostMapping
    public ResponseEntity<FamilyMemberResponse> create(
        @Valid @RequestBody FamilyMemberRequest request
    ) {
        Family family = familyService.findById(request.familyId());
        Member member = memberService.findById(request.memberId());

        FamilyMember familyMember = FamilyMemberMapper.toEntity(
            request,
            family,
            member
        );

        FamilyMember saved = familyMemberService.save(familyMember);

        return ResponseEntity.status(HttpStatus.CREATED)
            .body(FamilyMemberMapper.toResponse(saved));
    }

    @PutMapping("/{id}")
    public ResponseEntity<FamilyMemberResponse> update(
        @PathVariable UUID id,
        @Valid @RequestBody FamilyMemberRequest request
    ) {
        FamilyMember familyMember = familyMemberService.findById(id);

        Family family = familyService.findById(request.familyId());
        Member member = memberService.findById(request.memberId());

        FamilyMemberMapper.updateEntity(
            familyMember,
            request,
            family,
            member
        );

        FamilyMember updated = familyMemberService.save(familyMember);

        return ResponseEntity.ok(
            FamilyMemberMapper.toResponse(updated)
        );
    }
}