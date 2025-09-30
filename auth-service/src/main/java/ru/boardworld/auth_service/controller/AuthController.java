package ru.boardworld.auth_service.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.boardworld.auth_service.dto.request.LoginRequest;
import ru.boardworld.auth_service.dto.request.RefreshRequest;
import ru.boardworld.auth_service.dto.response.TokenResponse;
import ru.boardworld.auth_service.service.AuthService;
import ru.boardworld.commons.web.security.model.user.AuthenticatedUser;
import ru.boardworld.user.dto.request.CreateUserDto;

@Slf4j
@RestController
@RequestMapping("${bw.web.auth-base-url}")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;
    private final AuthenticationManager authenticationManager;

    @PostMapping("/register")
    public TokenResponse register(
            @Valid @RequestBody CreateUserDto request) {
        return authService.register(request);
    }

    @PostMapping("/login")
    public TokenResponse login(@Valid @RequestBody LoginRequest request) {
        Authentication authenticate = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword()));
        AuthenticatedUser authenticatedUser = (AuthenticatedUser) authenticate.getPrincipal();
        return authService.login(authenticatedUser);
    }

    @PostMapping("/refresh")
    public TokenResponse refreshToken(
            @Valid @RequestBody RefreshRequest request) {
        return authService.refreshToken(request);
    }

    @PostMapping("/logout")
    public void logout(@AuthenticationPrincipal AuthenticatedUser authenticatedUser) {
        authService.logout(authenticatedUser);
    }

}