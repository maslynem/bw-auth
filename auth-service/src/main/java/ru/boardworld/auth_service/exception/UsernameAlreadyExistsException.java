package ru.boardworld.auth_service.exception;

public class UsernameAlreadyExistsException extends UserCreateException {
    public UsernameAlreadyExistsException(String message) {
        super(message);
    }
}
