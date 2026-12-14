package com.stTheresaSystem.administration.repository;

import com.stTheresaSystem.administration.entity.UserSession;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface UserSessionRepository extends JpaRepository<UserSession, UUID> {
}
