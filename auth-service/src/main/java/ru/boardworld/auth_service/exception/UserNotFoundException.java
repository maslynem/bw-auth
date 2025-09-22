package ru.boardworld.auth_service.exception;


import ru.boardworld.commons.rest.exception.exception.db.EntityNotFoundException;

import java.util.UUID;

public class UserNotFoundException extends EntityNotFoundException {
    public UserNotFoundException(String username) {
        super("User", username);
    }
    public UserNotFoundException(UUID id) {
        super("User", id.toString());
    }
}
