package com.stTheresaSystem.organization.controller;

import com.stTheresaSystem.organization.dto.ParishRequest;
import com.stTheresaSystem.organization.dto.ParishResponse;
import com.stTheresaSystem.organization.entity.Parish;
import com.stTheresaSystem.organization.mapper.ParishMapper;
import com.stTheresaSystem.organization.service.ParishService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/organization/parishes")
public class ParishController {

    private final ParishService service;

    public ParishController(ParishService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<ParishResponse>> findAll() {
        return ResponseEntity.ok(
                service.findAll().stream()
                        .map(ParishMapper::toResponse)
                        .toList()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ParishResponse> findById(@PathVariable UUID id) {
        return ResponseEntity.ok(
                ParishMapper.toResponse(service.findById(id))
        );
    }

    @PostMapping
    public ResponseEntity<ParishResponse> create(
            @Valid @RequestBody ParishRequest request
    ) {
        Parish parish = ParishMapper.toEntity(request);
        Parish saved = service.save(parish);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ParishMapper.toResponse(saved));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ParishResponse> update(
            @PathVariable UUID id,
            @Valid @RequestBody ParishRequest request
    ) {
        Parish parish = service.findById(id);
        ParishMapper.updateEntity(parish, request);

        return ResponseEntity.ok(
                ParishMapper.toResponse(service.save(parish))
        );
    }
}