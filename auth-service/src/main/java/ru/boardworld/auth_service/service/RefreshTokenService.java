package ru.boardworld.auth_service.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.boardworld.auth_service.mapper.RefreshTokenMapper;
import ru.boardworld.auth_service.model.token.RefreshTokenEntity;
import ru.boardworld.auth_service.model.user.User;
import ru.boardworld.auth_service.repository.RefreshTokenRepository;
import ru.boardworld.commons.web.security.dto.RefreshTokenDto;

@Service
@RequiredArgsConstructor
public class RefreshTokenService {
    private final RefreshTokenRepository refreshTokenRepository;
    private final RefreshTokenMapper refreshTokenMapper;

    public RefreshTokenEntity save(User user, RefreshTokenDto tokenDto) {
        RefreshTokenEntity refreshTokenEntity = refreshTokenMapper.toEntity(tokenDto, user, false);
        return refreshTokenRepository.save(refreshTokenEntity);
    }
}
