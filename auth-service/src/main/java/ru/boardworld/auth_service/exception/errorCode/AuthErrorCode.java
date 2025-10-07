package ru.boardworld.auth_service.exception.errorCode;

import org.springframework.http.HttpStatus;
import ru.boardworld.commons.rest.exception.model.ApiErrorDetails;
import ru.boardworld.commons.rest.exception.model.ErrorCode;
import ru.boardworld.commons.rest.exception.model.details.EmptyDetails;

public enum AuthErrorCode implements ErrorCode {
    REFRESH_TOKEN_NOT_FOUND(EmptyDetails.class, HttpStatus.UNAUTHORIZED);

    private final Class<? extends ApiErrorDetails> detailsClass;
    private final HttpStatus defaultHttpStatus;


    AuthErrorCode(Class<? extends ApiErrorDetails> detailsClass, HttpStatus defaultHttpStatus) {
        this.detailsClass = detailsClass;
        this.defaultHttpStatus = defaultHttpStatus;
    }

    @Override
    public HttpStatus getHttpStatus() {
        return defaultHttpStatus;
    }

    @Override
    public Class<? extends ApiErrorDetails> getDetailsClass() {
        return detailsClass;
    }

    @Override
    public String getCodeName() {
        return this.name();
    }
}
