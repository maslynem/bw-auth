package ru.boardworld.auth_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.boardworld.auth_service.model.token.RefreshTokenEntity;
import ru.boardworld.auth_service.model.user.User;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface RefreshTokenRepository extends JpaRepository<RefreshTokenEntity, UUID> {

    List<RefreshTokenEntity> findByUser(User user);

    Optional<RefreshTokenEntity> findByTokenHashAndRevokedFalse(String token);

    Optional<RefreshTokenEntity> findByTokenHash(String tokenHash);

    long deleteByRevokedTrue();

}