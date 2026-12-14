package com.stTheresaSystem.administration.repository;

import com.stTheresaSystem.administration.entity.UserRole;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface UserRoleRepository extends JpaRepository<UserRole, UUID> {
}
