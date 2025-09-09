package ru.boardworld.auth_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.boardworld.auth_service.model.role.Role;

public interface RoleRepository extends JpaRepository<Role, Integer> {
    Role findByName(String name);
}