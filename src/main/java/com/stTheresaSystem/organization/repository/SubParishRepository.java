package com.stTheresaSystem.organization.repository;

import com.stTheresaSystem.organization.entity.SubParish;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface SubParishRepository extends JpaRepository<SubParish, UUID> {
}
