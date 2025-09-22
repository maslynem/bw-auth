package ru.boardworld.auth_service.exception;

import ru.boardworld.auth_service.exception.errorCode.AuthErrorCode;
import ru.boardworld.auth_service.exception.errorCode.details.AlreadyExistsDetails;
import ru.boardworld.commons.rest.exception.exception.AbstractApiException;

public class UsernameAlreadyExistsException extends AbstractApiException {
    public UsernameAlreadyExistsException(String username) {
        super(AuthErrorCode.USERNAME_ALREADY_EXISTS, new AlreadyExistsDetails(username));
    }
}