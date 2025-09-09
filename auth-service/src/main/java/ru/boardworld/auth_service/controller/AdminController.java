package ru.boardworld.auth_service.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import ru.boardworld.auth_service.service.AdminService;

import java.util.UUID;

@RestController
@RequestMapping("${dw.web.base-url}")
@RequiredArgsConstructor
public class AdminController {
    private final AdminService adminService;

    @PostMapping("/admin/users/{userId}/roles")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> assignRoleToUser(
            @PathVariable UUID userId,
            @RequestParam String roleName) {
        adminService.assignRoleToUser(userId, roleName);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/admin/users/{userId}/roles/{roleName}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> removeRoleFromUser(
            @PathVariable UUID userId,
            @PathVariable String roleName) {

        adminService.removeRoleFromUser(userId, roleName);
        return ResponseEntity.ok().build();
    }
}
