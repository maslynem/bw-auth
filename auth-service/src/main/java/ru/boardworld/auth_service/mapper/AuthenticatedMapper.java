package ru.boardworld.auth_service.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;
import ru.boardworld.auth_service.model.user.User;
import ru.boardworld.commons.web.security.model.user.AuthenticatedUser;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = MappingConstants.ComponentModel.SPRING)
public interface AuthenticatedMapper {
    AuthenticatedUser toAuthenticated(User user);
}