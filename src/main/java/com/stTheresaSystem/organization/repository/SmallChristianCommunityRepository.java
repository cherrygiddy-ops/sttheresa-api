package com.stTheresaSystem.organization.repository;

import com.stTheresaSystem.organization.entity.SmallChristianCommunity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface SmallChristianCommunityRepository extends JpaRepository<SmallChristianCommunity, UUID> {

    @Query("""
        SELECT c FROM SmallChristianCommunity c
        JOIN FETCH c.subParish
        ORDER BY c.name ASC
    """)
    List<SmallChristianCommunity> findAllWithSubParish();

    @Query("""
        SELECT c FROM SmallChristianCommunity c
        JOIN FETCH c.subParish
        WHERE c.id = :id
    """)
    Optional<SmallChristianCommunity> findByIdWithSubParish(
        @Param("id") UUID id
    );
}