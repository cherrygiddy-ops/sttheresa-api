package com.stTheresaSystem.membership.controller;

import com.stTheresaSystem.membership.dto.MemberRequest;
import com.stTheresaSystem.membership.dto.MemberResponse;
import com.stTheresaSystem.membership.entity.Member;
import com.stTheresaSystem.membership.mapper.MemberMapper;
import com.stTheresaSystem.membership.service.MemberService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/membership/members")
public class MemberController {

    private final MemberService memberService;

    public MemberController(MemberService memberService) {
        this.memberService = memberService;
    }

    @GetMapping
    public List<MemberResponse> getAll() {
        return memberService.findAllWithDetails()
            .stream()
            .map(MemberMapper::toResponse)
            .toList();
    }

    @GetMapping("/{id}")
    public MemberResponse getById(@PathVariable UUID id) {
        Member member = memberService.findByIdWithDetails(id);
        return MemberMapper.toResponse(member);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MemberResponse create(@Valid @RequestBody MemberRequest request) {
        return MemberMapper.toResponse(memberService.create(request));
    }

    @PutMapping("/{id}")
    public MemberResponse update(
        @PathVariable UUID id,
        @Valid @RequestBody MemberRequest request
    ) {
        return MemberMapper.toResponse(memberService.update(id, request));
    }
}

