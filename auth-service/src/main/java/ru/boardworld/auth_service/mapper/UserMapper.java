package ru.boardworld.auth_service.mapper;

import org.mapstruct.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import ru.boardworld.auth_service.dto.request.CreateUserDto;
import ru.boardworld.auth_service.dto.response.ReadUserDto;
import ru.boardworld.auth_service.model.user.User;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = MappingConstants.ComponentModel.SPRING)
public abstract class UserMapper {
    @Autowired
    protected PasswordEncoder passwordEncoder;

    @Mapping(target = "passwordHash", expression = "java(passwordEncoder.encode(dto.getPassword()))")
    public abstract User toEntity(CreateUserDto dto);


    @Mapping(target = "passwordHash", expression = "java(passwordEncoder.encode(dto.getPassword()))")
    public abstract User merge(@MappingTarget User user, CreateUserDto dto);


    public abstract ReadUserDto toDto(User user);
}