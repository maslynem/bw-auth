package ru.boardworld.auth_service.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;
import ru.boardworld.commons.web.security.model.user.AuthenticatedUser;
import ru.boardworld.commons.web.security.model.user.Role;
import ru.boardworld.user.dto.response.internal.InReadUserDto;

import java.util.List;
import java.util.Set;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = MappingConstants.ComponentModel.SPRING)
public interface AuthenticatedMapper {
    AuthenticatedUser toAuthenticated(InReadUserDto user);

    default List<Role> map(Set<String> value) {
        return value.stream().map(Role::new).toList();
    }
}