package ru.boardworld.auth_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.boardworld.auth_service.model.token.RefreshTokenEntity;

import java.util.UUID;

public interface RefreshTokenRepository extends JpaRepository<RefreshTokenEntity, UUID> {
}