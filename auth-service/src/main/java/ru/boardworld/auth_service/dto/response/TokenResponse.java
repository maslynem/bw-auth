package ru.boardworld.auth_service.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import ru.boardworld.commons.web.security.dto.AccessTokenDto;
import ru.boardworld.commons.web.security.dto.RefreshTokenDto;

import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TokenResponse {
    private UUID userId;
    private UUID deviceId;
    private AccessTokenDto accessToken;
    private RefreshTokenDto refreshToken;
    private Boolean isGuest;
}
