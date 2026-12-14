package com.stTheresaSystem.membership.repository;

import com.stTheresaSystem.membership.entity.Member;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface MemberRepository extends JpaRepository<Member, UUID> {

    boolean existsByNationalId(String nationalId);

    @Query("""
        SELECT m FROM Member m
        JOIN FETCH m.subParish
        JOIN FETCH m.smallChristianCommunity
        ORDER BY m.fullName ASC
    """)
    List<Member> findAllWithDetails();

    @Query("""
        SELECT m FROM Member m
        JOIN FETCH m.subParish
        JOIN FETCH m.smallChristianCommunity
        WHERE m.id = :id
    """)
    Optional<Member> findByIdWithDetails(@Param("id") UUID id);
}
