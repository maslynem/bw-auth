package ru.boardworld.auth_service.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.boardworld.auth_service.mapper.AuthenticatedMapper;
import ru.boardworld.commons.web.security.model.user.AuthenticatedUser;
import ru.boardworld.user.api.UserServiceApi;
import ru.boardworld.user.dto.response.internal.InReadUserDto;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthenticatedUserService implements UserDetailsService {
    private final UserServiceApi userServiceApi;
    private final AuthenticatedMapper authenticatedMapper;

    @Override
    @Transactional(readOnly = true)
    public AuthenticatedUser loadUserByUsername(String username) throws UsernameNotFoundException {
        InReadUserDto userDto = userServiceApi.findByUsername(username);
        return authenticatedMapper.toAuthenticated(userDto);
    }
}
