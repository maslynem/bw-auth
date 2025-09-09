package ru.boardworld.auth_service.exception;

public class EmailAlreadyExistsException extends UserCreateException {
    public EmailAlreadyExistsException(String message) {
        super(message);
    }
}
