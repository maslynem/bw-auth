package ru.boardworld.auth_service.controller;

import jakarta.websocket.server.PathParam;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.repository.query.Param;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import ru.boardworld.auth_service.dto.response.ReadUserDto;
import ru.boardworld.auth_service.service.UserService;
import ru.boardworld.commons.web.security.model.user.AuthenticatedUser;

@Slf4j
@RestController
@RequestMapping("${bw.web.user-base-url}")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @GetMapping("/me")
    public ReadUserDto getCurrentUser(@AuthenticationPrincipal AuthenticatedUser authenticatedUser) {
        return userService.findReadDtoById(authenticatedUser.getId());
    }

    @GetMapping("check-username")
    public void isUsernameAvailable(@RequestParam("username") String username) {
        userService.checkExistsByUsername(username);
    }

    @GetMapping("check-email")
    public void isEmailAvailable(@RequestParam("email") String email) {
        userService.checkExistsByEmail(email);
    }

}