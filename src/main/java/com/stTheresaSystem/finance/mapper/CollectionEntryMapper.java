package com.stTheresaSystem.finance.mapper;

import com.stTheresaSystem.finance.dto.CollectionEntryRequest;
import com.stTheresaSystem.finance.dto.CollectionEntryResponse;
import com.stTheresaSystem.finance.entity.CollectionEntry;
import com.stTheresaSystem.finance.entity.ParishCollection;
import com.stTheresaSystem.membership.entity.Family;
import com.stTheresaSystem.membership.entity.Member;

public final class CollectionEntryMapper {

    private CollectionEntryMapper() {}

    public static CollectionEntry toEntity(
            CollectionEntryRequest request,
            ParishCollection collection,
            Member member,
            Family family
    ) {
        CollectionEntry entity = new CollectionEntry();

        updateEntity(entity, request, collection, member, family);

        return entity;
    }

    public static void updateEntity(
            CollectionEntry entity,
            CollectionEntryRequest request,
            ParishCollection collection,
            Member member,
            Family family
    ) {
        entity.setCollection(collection);
        entity.setMember(member);
        entity.setFamily(family);
        entity.setAmount(request.amount());
        entity.setDescription(request.description());
    }

    public static CollectionEntryResponse toResponse(
            CollectionEntry entity
    ) {
        return new CollectionEntryResponse(
                entity.getId(),
                entity.getCollection().getId(),
                entity.getMember() != null
                        ? entity.getMember().getId()
                        : null,
                entity.getMember() != null
                        ? entity.getMember().getFullName()
                        : null,
                entity.getFamily() != null
                        ? entity.getFamily().getId()
                        : null,
                entity.getFamily() != null
                        ? entity.getFamily().getFamilyName()
                        : null,
                entity.getAmount(),
                entity.getDescription()
        );
    }
}
