package ru.boardworld.auth_service.exception;

import ru.boardworld.commons.rest.exception.exception.AbstractApiException;
import ru.boardworld.commons.rest.exception.model.details.EmptyDetails;

import static ru.boardworld.auth_service.exception.errorCode.AuthErrorCode.REFRESH_TOKEN_NOT_FOUND;

public class RefreshTokenNotFoundException extends AbstractApiException {

    public RefreshTokenNotFoundException() {
        super(REFRESH_TOKEN_NOT_FOUND, EmptyDetails.INSTANCE);
    }
}
