package ru.boardworld.auth_service.exception.errorCode;

import org.springframework.http.HttpStatus;
import ru.boardworld.auth_service.exception.errorCode.details.AlreadyExistsDetails;
import ru.boardworld.commons.rest.exception.model.ApiErrorDetails;
import ru.boardworld.commons.rest.exception.model.ErrorCode;
import ru.boardworld.commons.web.security.model.errorCode.details.*;

public enum AuthErrorCode implements ErrorCode {
    EMAIL_ALREADY_EXISTS(AlreadyExistsDetails.class, HttpStatus.BAD_REQUEST),
    USERNAME_ALREADY_EXISTS(AlreadyExistsDetails.class, HttpStatus.BAD_REQUEST)
    ;

    private final Class<? extends ApiErrorDetails> details;
    private final HttpStatus httpStatus;

    AuthErrorCode(Class<? extends ApiErrorDetails> details, HttpStatus httpStatus) {
        this.details = details;
        this.httpStatus = httpStatus;
    }

    @Override
    public HttpStatus getHttpStatus() {
        return httpStatus;
    }

    @Override
    public Class<? extends ApiErrorDetails> getDetailsClass() {
        return details;
    }
}
