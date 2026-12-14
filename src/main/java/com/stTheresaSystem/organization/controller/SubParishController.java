package com.stTheresaSystem.organization.controller;

import com.stTheresaSystem.organization.dto.SubParishRequest;
import com.stTheresaSystem.organization.dto.SubParishResponse;
import com.stTheresaSystem.organization.entity.SubParish;
import com.stTheresaSystem.organization.mapper.SubParishMapper;
import com.stTheresaSystem.organization.service.SubParishService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/organization/sub-parishes")
public class SubParishController {

    private final SubParishService service;

    public SubParishController(SubParishService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<SubParishResponse>> findAll() {
        return ResponseEntity.ok(
            service.findAll().stream()
                .map(SubParishMapper::toResponse)
                .toList()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<SubParishResponse> findById(
        @PathVariable UUID id
    ) {
        return ResponseEntity.ok(
            SubParishMapper.toResponse(service.findById(id))
        );
    }

    @PostMapping
    public ResponseEntity<SubParishResponse> create(
        @Valid @RequestBody SubParishRequest request
    ) {
        SubParish saved = service.save(
            SubParishMapper.toEntity(request)
        );

        return ResponseEntity.status(HttpStatus.CREATED)
            .body(SubParishMapper.toResponse(saved));
    }

    @PutMapping("/{id}")
    public ResponseEntity<SubParishResponse> update(
        @PathVariable UUID id,
        @Valid @RequestBody SubParishRequest request
    ) {
        SubParish entity = service.findById(id);
        SubParishMapper.updateEntity(entity, request);

        return ResponseEntity.ok(
            SubParishMapper.toResponse(service.save(entity))
        );
    }
}
