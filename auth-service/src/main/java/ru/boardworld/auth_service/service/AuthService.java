package ru.boardworld.auth_service.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;
import ru.boardworld.auth_service.dto.request.*;
import ru.boardworld.auth_service.dto.response.TokenResponse;
import ru.boardworld.auth_service.dto.response.UserResponse;
import ru.boardworld.auth_service.mapper.AuthenticatedMapper;
import ru.boardworld.auth_service.model.user.User;
import ru.boardworld.commons.rest.exception.exception.db.EntityNotFoundException;
import ru.boardworld.commons.web.security.dto.AccessTokenDto;
import ru.boardworld.commons.web.security.dto.RefreshTokenDto;
import ru.boardworld.commons.web.security.model.user.AuthenticatedUser;
import ru.boardworld.commons.web.security.service.JwtCreator;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthService {
    private final AuthenticatedMapper authenticatedMapper;
    private final UserService userService;
    private final RefreshTokenService refreshTokenService;
    private final JwtCreator jwtCreator;
    private final AuthenticationManager authenticationManager;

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

    public TokenResponse refreshToken(RefreshRequest request) {
        return null;
    }

    public void logout(LogoutRequest request) {

    }

    public UserResponse getCurrentUser() {
        return null;
    }

    private TokenResponse generateNewTokens(User user) {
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
