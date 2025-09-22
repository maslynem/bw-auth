package ru.boardworld.auth_service.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import ru.boardworld.auth_service.dto.request.*;
import ru.boardworld.auth_service.dto.response.TokenResponse;
import ru.boardworld.auth_service.dto.response.ReadUserDto;
import ru.boardworld.auth_service.service.AuthService;
import ru.boardworld.commons.web.security.model.user.AuthenticatedUser;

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
        TokenResponse tokenResponse = authService.login(authenticatedUser);
        log.info(tokenResponse.getAccessToken().getToken());
        log.info(tokenResponse.getRefreshToken().getToken());
        return tokenResponse;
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

    @GetMapping("/me")
    public ReadUserDto getCurrentUser(@AuthenticationPrincipal AuthenticatedUser authenticatedUser) {
        return authService.getCurrentUser(authenticatedUser);
    }

}