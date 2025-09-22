package ru.boardworld.auth_service.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import ru.boardworld.auth_service.model.token.RefreshTokenEntity;
import ru.boardworld.auth_service.model.user.User;
import ru.boardworld.commons.web.security.dto.RefreshTokenDto;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = MappingConstants.ComponentModel.SPRING)
public abstract class RefreshTokenMapper {

    @Autowired
    protected PasswordEncoder passwordEncoder;

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "revoked", ignore = true)
    @Mapping(target = "user", source = "user")
    @Mapping(target = "createdAt", source = "refreshToken.createdAt")
    @Mapping(target = "tokenHash", expression = "java(passwordEncoder.encode(refreshToken.getToken()))")
    public abstract RefreshTokenEntity toEntity(RefreshTokenDto refreshToken, User user);
}