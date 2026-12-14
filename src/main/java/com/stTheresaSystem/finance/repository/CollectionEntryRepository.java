package com.stTheresaSystem.finance.repository;

import com.stTheresaSystem.finance.entity.CollectionEntry;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CollectionEntryRepository extends JpaRepository<CollectionEntry, UUID> {
}
