package com.stTheresaSystem.membership.repository;

import com.stTheresaSystem.membership.entity.Family;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface FamilyRepository extends JpaRepository<Family, UUID> {
}
