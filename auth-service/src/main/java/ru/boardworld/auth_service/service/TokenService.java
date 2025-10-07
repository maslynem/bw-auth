package ru.boardworld.auth_service.service;

import io.jsonwebtoken.Claims;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.boardworld.auth_service.dto.response.TokenResponse;
import ru.boardworld.auth_service.exception.RefreshTokenNotFoundException;
import ru.boardworld.auth_service.mapper.AuthenticatedMapper;
import ru.boardworld.auth_service.model.token.RefreshTokenEntity;
import ru.boardworld.auth_service.repository.RefreshTokenRepository;
import ru.boardworld.auth_service.utils.EncoderUtils;
import ru.boardworld.commons.web.security.dto.AccessTokenDto;
import ru.boardworld.commons.web.security.dto.RefreshTokenDto;
import ru.boardworld.commons.web.security.model.user.AuthenticatedUser;
import ru.boardworld.commons.web.security.service.JwtCreator;
import ru.boardworld.commons.web.security.service.JwtValidator;
import ru.boardworld.user.dto.response.internal.InReadUserDto;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TokenService {
    private final RefreshTokenRepository refreshTokenRepository;
    private final AuthenticatedMapper authenticatedMapper;
    private final EncoderUtils encoder;
    private final JwtCreator jwtCreator;
    private final JwtValidator jwtValidator;

    @Transactional
    public TokenResponse generateNewTokens(InReadUserDto user) {
        AuthenticatedUser authenticated = authenticatedMapper.toAuthenticated(user);
        return generateTokens(authenticated);
    }

    @Transactional
    public TokenResponse generateNewTokens(AuthenticatedUser authenticated) {
        return generateTokens(authenticated);
    }

    private TokenResponse generateTokens(AuthenticatedUser authenticated) {
        revokeAllForUser(authenticated.getId());
        AccessTokenDto accessToken = jwtCreator.generateAccessToken(authenticated);
        RefreshTokenDto refreshToken = jwtCreator.generateRefreshToken(authenticated);
        save(refreshToken, authenticated.getId());
        return new TokenResponse(
                authenticated.getId(),
                accessToken,
                refreshToken
        );
    }

    @Transactional
    public RefreshTokenEntity save(RefreshTokenDto tokenDto, UUID userId) {
        RefreshTokenEntity refreshTokenEntity = new RefreshTokenEntity();
        refreshTokenEntity.setUserId(userId);
        refreshTokenEntity.setCreatedAt(tokenDto.getCreatedAt());
        refreshTokenEntity.setExpiresAt(tokenDto.getExpiresAt());
        refreshTokenEntity.setRevoked(false);
        refreshTokenEntity.setTokenHash(encoder.hmacSha256Hex(tokenDto.getToken()));
        return refreshTokenRepository.save(refreshTokenEntity);
    }

    @Transactional(readOnly = true)
    public RefreshTokenEntity findByTokenAndRevokedFalse(String refreshToken) {
        String tokenHash = encoder.hmacSha256Hex(refreshToken);
        return refreshTokenRepository.findByTokenHashAndRevokedFalse(tokenHash)
                .orElseThrow(RefreshTokenNotFoundException::new);
    }

    @Transactional
    public void revokeAllForUser(UUID userId) {
        List<RefreshTokenEntity> tokens = refreshTokenRepository.findByUserId(userId);
        tokens.forEach(t -> t.setRevoked(true));
        refreshTokenRepository.saveAll(tokens);
    }

    public Claims validateToken(String token) {
        return jwtValidator.validateToken(token);
    }
}
