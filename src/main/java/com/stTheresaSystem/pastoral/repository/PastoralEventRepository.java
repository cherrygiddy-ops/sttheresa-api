package com.stTheresaSystem.pastoral.repository;

import com.stTheresaSystem.pastoral.entity.PastoralEvent;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface PastoralEventRepository extends JpaRepository<PastoralEvent, UUID> {
}
