package com.stTheresaSystem.membership.controller;

import com.stTheresaSystem.membership.dto.FamilyRequest;
import com.stTheresaSystem.membership.dto.FamilyResponse;
import com.stTheresaSystem.membership.entity.Family;
import com.stTheresaSystem.membership.entity.Member;
import com.stTheresaSystem.membership.mapper.FamilyMapper;
import com.stTheresaSystem.membership.service.FamilyService;
import com.stTheresaSystem.membership.service.MemberService;
import com.stTheresaSystem.organization.entity.Village;
import com.stTheresaSystem.organization.service.VillageService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/membership/families")
public class FamilyController {

    private final FamilyService familyService;
    private final VillageService villageService;
    private final MemberService memberService;

    public FamilyController(
        FamilyService familyService,
        VillageService villageService,
        MemberService memberService
    ) {
        this.familyService = familyService;
        this.villageService = villageService;
        this.memberService = memberService;
    }

    @GetMapping
    public ResponseEntity<List<FamilyResponse>> findAll() {
        List<FamilyResponse> families = familyService.findAll()
            .stream()
            .map(FamilyMapper::toResponse)
            .toList();

        return ResponseEntity.ok(families);
    }

    @GetMapping("/{id}")
    public ResponseEntity<FamilyResponse> findById(@PathVariable UUID id) {
        Family family = familyService.findById(id);
        return ResponseEntity.ok(FamilyMapper.toResponse(family));
    }

    @PostMapping
    public ResponseEntity<FamilyResponse> create(
        @Valid @RequestBody FamilyRequest request
    ) {
        Village village = villageService.findById(request.villageId());

        Member householdHead = request.householdHeadId() != null
            ? memberService.findById(request.householdHeadId())
            : null;

        Family family = FamilyMapper.toEntity(
            request,
            village,
            householdHead
        );

        Family saved = familyService.save(family);

        return ResponseEntity.status(HttpStatus.CREATED)
            .body(FamilyMapper.toResponse(saved));
    }

    @PutMapping("/{id}")
    public ResponseEntity<FamilyResponse> update(
        @PathVariable UUID id,
        @Valid @RequestBody FamilyRequest request
    ) {
        Family family = familyService.findById(id);

        Village village = villageService.findById(request.villageId());

        Member householdHead = request.householdHeadId() != null
            ? memberService.findById(request.householdHeadId())
            : null;

        FamilyMapper.updateEntity(
            family,
            request,
            village,
            householdHead
        );

        Family updated = familyService.save(family);

        return ResponseEntity.ok(FamilyMapper.toResponse(updated));
    }
}