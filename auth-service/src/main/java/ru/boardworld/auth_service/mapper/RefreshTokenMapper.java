package ru.boardworld.auth_service.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;
import ru.boardworld.auth_service.model.token.RefreshTokenEntity;
import ru.boardworld.auth_service.model.user.User;
import ru.boardworld.commons.web.security.dto.RefreshTokenDto;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = MappingConstants.ComponentModel.SPRING)
public interface RefreshTokenMapper {

    @Mapping(target = RefreshTokenEntity.Fields.user, source = "user")
    @Mapping(target = RefreshTokenEntity.Fields.revoked, source = "revoked")
    RefreshTokenEntity toEntity(RefreshTokenDto refreshToken, User user, boolean revoked);
}