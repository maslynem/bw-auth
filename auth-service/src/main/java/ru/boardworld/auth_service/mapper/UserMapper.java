package ru.boardworld.auth_service.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import ru.boardworld.auth_service.dto.request.CreateUserDto;
import ru.boardworld.auth_service.dto.response.ReadUserDto;
import ru.boardworld.auth_service.model.user.User;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = MappingConstants.ComponentModel.SPRING, imports = {java.time.OffsetDateTime.class})
public abstract class UserMapper {
    @Autowired
    protected PasswordEncoder passwordEncoder;

    @Mapping(target = "passwordHash", expression = "java(passwordEncoder.encode(dto.getPassword()))")
    @Mapping(target = "lastLogin", expression = "java(OffsetDateTime.now())")
    @Mapping(target = "createdAt", expression = "java(OffsetDateTime.now())")
    public abstract User toEntity(CreateUserDto dto);

    public abstract ReadUserDto toDto(User user);
}