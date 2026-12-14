package com.stTheresaSystem.administration.repository;

import com.stTheresaSystem.administration.entity.SystemUser;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface SystemUserRepository extends JpaRepository<SystemUser, UUID> {
}
