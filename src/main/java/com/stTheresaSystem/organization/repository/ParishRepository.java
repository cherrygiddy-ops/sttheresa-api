package com.stTheresaSystem.organization.repository;

import com.stTheresaSystem.organization.entity.Parish;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ParishRepository extends JpaRepository<Parish, UUID> {
}
