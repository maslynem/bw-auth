package ru.boardworld.auth_service.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import ru.boardworld.auth_service.model.token.RefreshTokenEntity;
import ru.boardworld.commons.web.security.dto.RefreshTokenDto;

import java.util.UUID;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = MappingConstants.ComponentModel.SPRING)
public abstract class RefreshTokenMapper {

    @Autowired
    protected PasswordEncoder passwordEncoder;

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "revoked", ignore = true)
    @Mapping(target = "userId", source = "userId")
    @Mapping(target = "createdAt", source = "refreshToken.createdAt")
    @Mapping(target = "tokenHash", expression = "java(passwordEncoder.encode(refreshToken.getToken()))")
    public abstract RefreshTokenEntity toEntity(RefreshTokenDto refreshToken, UUID userId);
}