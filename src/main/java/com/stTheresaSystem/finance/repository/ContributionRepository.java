package com.stTheresaSystem.finance.repository;

import com.stTheresaSystem.finance.entity.Contribution;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ContributionRepository extends JpaRepository<Contribution, UUID> {
}
