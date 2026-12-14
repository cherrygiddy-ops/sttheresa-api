package com.stTheresaSystem.finance.repository;

import com.stTheresaSystem.finance.entity.ParishCollection;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ParishCollectionRepository extends JpaRepository<ParishCollection, UUID> {
}
