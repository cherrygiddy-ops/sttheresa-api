package com.stTheresaSystem.finance.mapper;

import com.stTheresaSystem.finance.dto.JournalEntryRequest;
import com.stTheresaSystem.finance.dto.JournalEntryResponse;
import com.stTheresaSystem.finance.entity.JournalEntry;

import java.util.UUID;

public final class JournalEntryMapper {

    private JournalEntryMapper() {}

    public static JournalEntry toEntity(JournalEntryRequest request) {
        JournalEntry entity = new JournalEntry();
        updateEntity(entity, request);
        return entity;
    }

    public static void updateEntity(
            JournalEntry entity,
            JournalEntryRequest request
    ) {
        entity.setReference(request.reference());
        entity.setEntryDate(request.entryDate());
        entity.setDescription(request.description());
    }

    public static JournalEntryResponse toResponse(JournalEntry entity) {
        return new JournalEntryResponse(
                entity.getId(),
                entity.getReference(),
                entity.getEntryDate(),
                entity.getDescription(),
                entity.getStatus(),
                entity.getPostedAt(),
                parseUuid(entity.getPostedBy()),
                entity.getReversalOf() != null
                        ? entity.getReversalOf().getId()
                        : null
        );
    }

    private static UUID parseUuid(String value) {
        if (value == null || value.isBlank()) {
            return null;
        }

        try {
            return UUID.fromString(value);
        } catch (IllegalArgumentException exception) {
            return null;
        }
    }
}