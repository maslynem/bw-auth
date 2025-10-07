package ru.boardworld.auth_service.service;

import io.jsonwebtoken.Claims;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import ru.boardworld.auth_service.dto.request.LoginRequest;
import ru.boardworld.auth_service.dto.request.RefreshRequest;
import ru.boardworld.auth_service.dto.response.TokenResponse;
import ru.boardworld.commons.web.security.model.user.AuthenticatedUser;
import ru.boardworld.user.api.UserServiceApi;
import ru.boardworld.user.dto.request.CreateUserDto;
import ru.boardworld.user.dto.response.internal.InReadUserDto;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthService {
    private final UserServiceApi userServiceApi;
    private final TokenService tokenService;
    private final AuthenticationManager authenticationManager;

    @Transactional
    public TokenResponse register(CreateUserDto request) {
        InReadUserDto user = userServiceApi.create(request);
        return tokenService.generateNewTokens(user);
    }

    @Transactional
    public TokenResponse login(LoginRequest request) {
        var authenticationToken = new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword());
        Authentication authenticate = authenticationManager.authenticate(authenticationToken);
        AuthenticatedUser user = (AuthenticatedUser) authenticate.getPrincipal();
        return tokenService.generateNewTokens(user);
    }

    @Transactional
    public TokenResponse refreshToken(RefreshRequest request) {
        String refreshToken = request.getRefreshToken();
        Claims claims = tokenService.validateToken(refreshToken);
        tokenService.findByTokenAndRevokedFalse(refreshToken);
        UUID id = UUID.fromString(claims.getSubject());
        InReadUserDto user = userServiceApi.findById(id);
        return tokenService.generateNewTokens(user);
    }

    @Transactional
    public void logout(AuthenticatedUser authenticatedUser) {
        tokenService.revokeAllForUser(authenticatedUser.getId());
    }
}
