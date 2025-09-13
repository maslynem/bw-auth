package ru.boardworld.auth_service.service;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.boardworld.auth_service.mapper.RefreshTokenMapper;
import ru.boardworld.auth_service.model.token.RefreshTokenEntity;
import ru.boardworld.auth_service.model.user.User;
import ru.boardworld.auth_service.repository.RefreshTokenRepository;
import ru.boardworld.commons.web.security.dto.RefreshTokenDto;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RefreshTokenService {
    private final RefreshTokenRepository refreshTokenRepository;
    private final RefreshTokenMapper refreshTokenMapper;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public RefreshTokenEntity save(User user, RefreshTokenDto tokenDto) {
        RefreshTokenEntity refreshTokenEntity = refreshTokenMapper.toEntity(tokenDto, user);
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
    public void revokeAllForUser(User user) {
        List<RefreshTokenEntity> tokens = refreshTokenRepository.findByUser(user);
        tokens.forEach(t -> t.setRevoked(true));
        refreshTokenRepository.saveAll(tokens);
    }
}
