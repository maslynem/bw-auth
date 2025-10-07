package ru.boardworld.auth_service.job;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import ru.boardworld.auth_service.repository.RefreshTokenRepository;

@Component
@RequiredArgsConstructor
@Slf4j
public class RefreshTokenCleanupScheduler {
    private final RefreshTokenRepository refreshTokenRepository;

    @Scheduled(cron = "${bw.auth.cleanup.cron}")
    @Transactional
    public void cleanupRevokedTokens() {
        try {
            long deleted = refreshTokenRepository.deleteByRevokedTrue();
            log.info("RefreshTokenCleanup: deleted {} revoked refresh tokens ", deleted);
        } catch (Exception ex) {
            log.error("RefreshTokenCleanup failed: {}", ex.getMessage(), ex);
        }
    }
}
