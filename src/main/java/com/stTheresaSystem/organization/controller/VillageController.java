package com.stTheresaSystem.organization.controller;

import com.stTheresaSystem.organization.dto.VillageRequest;
import com.stTheresaSystem.organization.dto.VillageResponse;
import com.stTheresaSystem.organization.entity.SmallChristianCommunity;
import com.stTheresaSystem.organization.entity.Village;
import com.stTheresaSystem.organization.mapper.VillageMapper;
import com.stTheresaSystem.organization.service.SmallChristianCommunityService;
import com.stTheresaSystem.organization.service.VillageService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/organization/villages")
public class VillageController {

    private final VillageService service;
    private final SmallChristianCommunityService sccService;

    public VillageController(
            VillageService service,
            SmallChristianCommunityService sccService
    ) {
        this.service = service;
        this.sccService = sccService;
    }

    @GetMapping
    public ResponseEntity<List<VillageResponse>> findAll() {
        return ResponseEntity.ok(
                service.findAll().stream()
                        .map(VillageMapper::toResponse)
                        .toList()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<VillageResponse> findById(
            @PathVariable UUID id
    ) {
        return ResponseEntity.ok(
                VillageMapper.toResponse(service.findById(id))
        );
    }

    @PostMapping
    public ResponseEntity<VillageResponse> create(
            @Valid @RequestBody VillageRequest request
    ) {
        SmallChristianCommunity scc =
                sccService.findById(request.sccId());

        Village entity = VillageMapper.toEntity(request, scc);
        Village saved = service.save(entity);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(VillageMapper.toResponse(saved));
    }

    @PutMapping("/{id}")
    public ResponseEntity<VillageResponse> update(
            @PathVariable UUID id,
            @Valid @RequestBody VillageRequest request
    ) {
        Village entity = service.findById(id);
        SmallChristianCommunity scc =
                sccService.findById(request.sccId());

        VillageMapper.updateEntity(entity, request, scc);

        return ResponseEntity.ok(
                VillageMapper.toResponse(service.save(entity))
        );
    }
}