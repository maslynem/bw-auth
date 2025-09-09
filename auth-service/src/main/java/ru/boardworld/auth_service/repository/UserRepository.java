package ru.boardworld.auth_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.boardworld.auth_service.model.user.User;

import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {
    Optional<User> findByDeviceId(UUID deviceId);

    boolean existsByUsername(String username);

    boolean existsByEmail(String email);

    Optional<User> findByUsername(String username);
}