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
    public User createUser(CreateUserDto dto) {
        checkExistsByUsername(dto.getUsername());
        checkExistsByEmail(dto.getEmail());
        Role userRole = roleRepository.findByName(RoleEnum.USER.name());
        User user = userMapper.toEntity(dto);
        user.setRoles(Set.of(userRole));
        userRepository.save(user);
        return user;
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

    public void checkExistsByUsername(String username) {
        if (userRepository.existsByUsername(username)) {
            throw new UsernameAlreadyExistsException(username);
        }
    }

    public void checkExistsByEmail(String email) {
        if (userRepository.existsByEmail(email)) {
            throw new EmailAlreadyExistsException(email);
        }
    }
}
