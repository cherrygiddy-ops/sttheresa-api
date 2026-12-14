package com.stTheresaSystem.organization.controller;

import com.stTheresaSystem.organization.dto.SmallChristianCommunityRequest;
import com.stTheresaSystem.organization.dto.SmallChristianCommunityResponse;
import com.stTheresaSystem.organization.entity.SmallChristianCommunity;
import com.stTheresaSystem.organization.entity.SubParish;
import com.stTheresaSystem.organization.mapper.SmallChristianCommunityMapper;
import com.stTheresaSystem.organization.service.SmallChristianCommunityService;
import com.stTheresaSystem.organization.service.SubParishService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/organization/sccs")
public class SmallChristianCommunityController {

    private final SmallChristianCommunityService service;
    private final SubParishService subParishService;

    public SmallChristianCommunityController(
        SmallChristianCommunityService service,
        SubParishService subParishService
    ) {
        this.service = service;
        this.subParishService = subParishService;
    }

    @GetMapping
    public ResponseEntity<List<SmallChristianCommunityResponse>> findAll() {
        return ResponseEntity.ok(
            service.findAllWithSubParish().stream()
                .map(SmallChristianCommunityMapper::toResponse)
                .toList()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<SmallChristianCommunityResponse> findById(
        @PathVariable UUID id
    ) {
        return ResponseEntity.ok(
            SmallChristianCommunityMapper.toResponse(
                service.findByIdWithSubParish(id)
            )
        );
    }

    @PostMapping
    public ResponseEntity<SmallChristianCommunityResponse> create(
        @Valid @RequestBody SmallChristianCommunityRequest request
    ) {
        SubParish subParish =
            subParishService.findById(request.subParishId());

        SmallChristianCommunity entity =
            SmallChristianCommunityMapper.toEntity(request, subParish);

        SmallChristianCommunity saved = service.save(entity);

        return ResponseEntity.status(HttpStatus.CREATED)
            .body(SmallChristianCommunityMapper.toResponse(saved));
    }

    @PutMapping("/{id}")
    public ResponseEntity<SmallChristianCommunityResponse> update(
        @PathVariable UUID id,
        @Valid @RequestBody SmallChristianCommunityRequest request
    ) {
        SmallChristianCommunity entity = service.findByIdWithSubParish(id);

        SubParish subParish =
            subParishService.findById(request.subParishId());

        SmallChristianCommunityMapper.updateEntity(
            entity, request, subParish
        );

        return ResponseEntity.ok(
            SmallChristianCommunityMapper.toResponse(
                service.save(entity)
            )
        );
    }
}
