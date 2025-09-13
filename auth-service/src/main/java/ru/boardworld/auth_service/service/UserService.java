package ru.boardworld.auth_service.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.boardworld.auth_service.dto.request.CreateUserDto;
import ru.boardworld.auth_service.dto.response.ReadUserDto;
import ru.boardworld.auth_service.exception.EmailAlreadyExistsException;
import ru.boardworld.auth_service.exception.UserNotFoundException;
import ru.boardworld.auth_service.exception.UsernameAlreadyExistsException;
import ru.boardworld.auth_service.mapper.UserMapper;
import ru.boardworld.auth_service.model.role.Role;
import ru.boardworld.auth_service.model.role.RoleEnum;
import ru.boardworld.auth_service.model.user.User;
import ru.boardworld.auth_service.repository.RoleRepository;
import ru.boardworld.auth_service.repository.UserRepository;

import java.time.OffsetDateTime;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserService {
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final UserMapper userMapper;

    @Transactional
    public User findOrCreateGuest(UUID deviceId) {
        Optional<User> existingUser = userRepository.findByDeviceId(deviceId);

        User user = existingUser.orElseGet(() -> createGuestUser(deviceId));
        user.setLastLogin(OffsetDateTime.now());
        user = userRepository.save(user);
        return user;
    }

    @Transactional
    public User createUser(CreateUserDto dto) {
        // Проверка уникальности email и username
        if (userRepository.existsByEmail(dto.getEmail())) {
            throw new EmailAlreadyExistsException("Пользователь с таким email уже существует");
        }

        if (userRepository.existsByUsername(dto.getUsername())) {
            throw new UsernameAlreadyExistsException("Пользователь с таким именем уже существует");
        }

        User user = userRepository.findByDeviceId(dto.getDeviceId())
                .map(guest -> userMapper.merge(guest, dto))
                .orElseGet(() -> userMapper.toEntity(dto));

        userRepository.save(user);
        return user;
    }

    private User createGuestUser(UUID deviceId) {
        log.info("Guest user for {} was created", deviceId);
        Role userRole = roleRepository.findByName(RoleEnum.USER.name());
        return User.builder()
                .deviceId(deviceId)
                .isGuest(true)
                .isActive(true)
                .createdAt(OffsetDateTime.now())
                .roles(Set.of(userRole))
                .build();
    }

    @Transactional(readOnly = true)
    public User findById(UUID id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));
    }

    @Transactional(readOnly = true)
    public ReadUserDto findReadDtoById(UUID id) {
        User user = findById(id);
        return userMapper.toDto(user);
    }
}
