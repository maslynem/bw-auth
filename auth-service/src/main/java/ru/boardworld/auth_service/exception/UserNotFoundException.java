package ru.boardworld.auth_service.exception;


import java.util.UUID;

//todo
public class UserNotFoundException extends RuntimeException {
    public UserNotFoundException(String username) {
        super(username);
    }

    public UserNotFoundException(UUID id) {
        super(id.toString());
    }
}
