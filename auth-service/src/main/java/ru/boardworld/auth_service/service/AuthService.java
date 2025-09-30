package ru.boardworld.auth_service.service;

import io.jsonwebtoken.Claims;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import ru.boardworld.auth_service.dto.request.RefreshRequest;
import ru.boardworld.auth_service.dto.response.TokenResponse;
import ru.boardworld.auth_service.mapper.AuthenticatedMapper;
import ru.boardworld.commons.web.security.dto.AccessTokenDto;
import ru.boardworld.commons.web.security.dto.RefreshTokenDto;
import ru.boardworld.commons.web.security.model.user.AuthenticatedUser;
import ru.boardworld.commons.web.security.service.JwtCreator;
import ru.boardworld.commons.web.security.service.JwtValidator;
import ru.boardworld.user.api.UserServiceApi;
import ru.boardworld.user.dto.request.CreateUserDto;
import ru.boardworld.user.dto.response.internal.InReadUserDto;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthService {
    private final AuthenticatedMapper authenticatedMapper;
    private final UserServiceApi userServiceApi;
    private final RefreshTokenService refreshTokenService;
    private final JwtCreator jwtCreator;
    private final JwtValidator jwtValidator;

    @Transactional
    public TokenResponse register(CreateUserDto request) {
        InReadUserDto user = userServiceApi.create(request);
        return generateNewTokens(user);
    }

    @Transactional
    public TokenResponse login(AuthenticatedUser authenticatedUser) {
        UUID id = authenticatedUser.getId();
        InReadUserDto user = userServiceApi.findById(id);
        return generateNewTokens(user);
    }

    @Transactional
    public TokenResponse refreshToken(RefreshRequest request) {
        
        String refreshToken = request.getRefreshToken();
        // Валидация refresh token
        Claims claims = jwtValidator.validateToken(refreshToken);
        // Проверка существования refresh token в базе
        refreshTokenService.findByTokenAndRevokedFalse(refreshToken);

        UUID id = UUID.fromString(claims.getSubject());
        InReadUserDto user = userServiceApi.findById(id);

        return generateNewTokens(user);
    }

    @Transactional
    public void logout(AuthenticatedUser authenticatedUser) {
        refreshTokenService.revokeAllForUser(authenticatedUser.getId());
    }


    private TokenResponse generateNewTokens(InReadUserDto user) {
        refreshTokenService.revokeAllForUser(user.getId());
        AuthenticatedUser authenticated = authenticatedMapper.toAuthenticated(user);
        // Генерация токенов
        AccessTokenDto accessToken = jwtCreator.generateAccessToken(authenticated);
        RefreshTokenDto refreshToken = jwtCreator.generateRefreshToken(authenticated);
        // Сохранение refresh token
        refreshTokenService.save(refreshToken, user.getId());
        return new TokenResponse(
                user.getId(),
                accessToken,
                refreshToken
        );
    }
}
