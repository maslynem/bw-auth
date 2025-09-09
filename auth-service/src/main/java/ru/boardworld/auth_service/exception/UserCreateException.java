package ru.boardworld.auth_service.exception;

public abstract class UserCreateException extends RuntimeException{
    public UserCreateException(String message) {
        super(message);
    }
}
