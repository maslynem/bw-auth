package ru.boardworld.auth_service.exception;

import ru.boardworld.auth_service.exception.errorCode.AuthErrorCode;
import ru.boardworld.auth_service.exception.errorCode.details.AlreadyExistsDetails;
import ru.boardworld.commons.rest.exception.exception.AbstractApiException;

public class EmailAlreadyExistsException extends AbstractApiException {
    public EmailAlreadyExistsException(String email) {
        super(AuthErrorCode.EMAIL_ALREADY_EXISTS, new AlreadyExistsDetails(email));
    }
}
