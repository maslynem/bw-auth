package ru.boardworld.auth_service.service;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.boardworld.auth_service.mapper.RefreshTokenMapper;
import ru.boardworld.auth_service.model.token.RefreshTokenEntity;
import ru.boardworld.auth_service.repository.RefreshTokenRepository;
import ru.boardworld.commons.web.security.dto.RefreshTokenDto;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RefreshTokenService {
    private final RefreshTokenRepository refreshTokenRepository;
    private final RefreshTokenMapper refreshTokenMapper;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public RefreshTokenEntity save(RefreshTokenDto tokenDto, UUID userId) {
        RefreshTokenEntity refreshTokenEntity = refreshTokenMapper.toEntity(tokenDto, userId);
        return refreshTokenRepository.save(refreshTokenEntity);
    }

    @Transactional(readOnly = true)
    public RefreshTokenEntity findByTokenAndRevokedFalse(String refreshToken) {
        String tokenHash = passwordEncoder.encode(refreshToken);
        return refreshTokenRepository.findByTokenHashAndRevokedFalse(tokenHash)
                .orElseThrow(RuntimeException::new); // todo
    }

    @Transactional
    public void revokeRefreshToken(String refreshToken) {
        String tokenHash = passwordEncoder.encode(refreshToken);
        RefreshTokenEntity refreshTokenEntity = refreshTokenRepository.findByTokenHash(tokenHash)
                .orElseThrow();//todo

        refreshTokenEntity.setRevoked(true);
        refreshTokenRepository.save(refreshTokenEntity);
    }

    @Transactional
    public void revokeAllForUser(UUID userId) {
        List<RefreshTokenEntity> tokens = refreshTokenRepository.findByUserId(userId);
        tokens.forEach(t -> t.setRevoked(true));
        refreshTokenRepository.saveAll(tokens);
    }
}
