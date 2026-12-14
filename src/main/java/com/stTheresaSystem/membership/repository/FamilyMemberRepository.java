package com.stTheresaSystem.membership.repository;

import com.stTheresaSystem.membership.entity.FamilyMember;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface FamilyMemberRepository extends JpaRepository<FamilyMember, UUID> {
}
