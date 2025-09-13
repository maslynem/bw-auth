package ru.boardworld.auth_service.service;

import io.jsonwebtoken.Claims;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Service;
import ru.boardworld.auth_service.dto.request.*;
import ru.boardworld.auth_service.dto.response.TokenResponse;
import ru.boardworld.auth_service.dto.response.ReadUserDto;
import ru.boardworld.auth_service.mapper.AuthenticatedMapper;
import ru.boardworld.auth_service.mapper.UserMapper;
import ru.boardworld.auth_service.model.token.RefreshTokenEntity;
import ru.boardworld.auth_service.model.user.User;
import ru.boardworld.commons.web.security.dto.AccessTokenDto;
import ru.boardworld.commons.web.security.dto.RefreshTokenDto;
import ru.boardworld.commons.web.security.model.user.AuthenticatedUser;
import ru.boardworld.commons.web.security.service.JwtCreator;
import ru.boardworld.commons.web.security.service.JwtValidator;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthService {
    private final AuthenticatedMapper authenticatedMapper;
    private final UserService userService;
    private final RefreshTokenService refreshTokenService;
    private final JwtCreator jwtCreator;
    private final JwtValidator jwtValidator;

    @Transactional
    public TokenResponse guestAuth(GuestRequest request) {
        User user = userService.findOrCreateGuest(request.getDeviceId());
        return generateNewTokens(user);
    }

    @Transactional
    public TokenResponse register(CreateUserDto request) {
        User user = userService.createUser(request);
        return generateNewTokens(user);
    }

    @Transactional
    public TokenResponse login(AuthenticatedUser authenticatedUser) {
        UUID id = authenticatedUser.getId();
        User user = userService.findById(id);
        return generateNewTokens(user);
    }

    @Transactional
    public TokenResponse refreshToken(RefreshRequest request) {
        String refreshToken = request.getRefreshToken();
        // Валидация refresh token
        Claims claims = jwtValidator.validateToken(refreshToken);
        UUID id = UUID.fromString(claims.getSubject());
        // Получение пользователя из refresh token
        User user = userService.findById(id);
        // Проверка существования refresh token в базе
       refreshTokenService.findByTokenAndRevokedFalse(refreshToken);
        return generateNewTokens(user);
    }

    @Transactional
    public void logout(AuthenticatedUser authenticatedUser) {
        User user = userService.findById(authenticatedUser.getId());
        refreshTokenService.revokeAllForUser(user);
    }

    public ReadUserDto getCurrentUser(AuthenticatedUser authenticatedUser) {
        return userService.findReadDtoById(authenticatedUser.getId());
    }

    private TokenResponse generateNewTokens(User user) {
        refreshTokenService.revokeAllForUser(user);
        AuthenticatedUser authenticated = authenticatedMapper.toAuthenticated(user);
        // Генерация токенов
        AccessTokenDto accessToken = jwtCreator.generateAccessToken(authenticated);
        RefreshTokenDto refreshToken = jwtCreator.generateRefreshToken(authenticated);
        // Сохранение refresh token
        refreshTokenService.save(user, refreshToken);
        return new TokenResponse(
                user.getId(),
                user.getDeviceId(),
                accessToken,
                refreshToken,
                user.getIsGuest()
        );
    }
}
