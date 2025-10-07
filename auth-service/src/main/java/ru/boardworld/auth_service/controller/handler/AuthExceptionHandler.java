package ru.boardworld.auth_service.controller.handler;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import ru.boardworld.commons.rest.exception.handler.ApiErrorFactory;
import ru.boardworld.commons.rest.exception.logger.ApiErrorLogger;
import ru.boardworld.commons.rest.exception.model.ApiError;
import ru.boardworld.commons.rest.exception.model.ApiErrorDetails;
import ru.boardworld.commons.rest.exception.model.ErrorCode;
import ru.boardworld.commons.rest.exception.model.details.EmptyDetails;
import ru.boardworld.commons.web.security.model.errorCode.SecurityErrorCode;

@Slf4j
@ControllerAdvice
@RequiredArgsConstructor
public class AuthExceptionHandler {
    private final ApiErrorFactory apiErrorFactory;
    private final ApiErrorLogger apiErrorLogger;

    /**
     * --- 401: Authentication error ---
     * Обрабатывает ошибки аутентификации, например, неверный пароль при логине.
     */
    @ExceptionHandler(AuthenticationException.class)
    public ResponseEntity<ApiError> handleAuthenticationException(AuthenticationException ex, HttpServletRequest request) {
        ErrorCode errorCode = SecurityErrorCode.BAD_CREDENTIALS;
        ApiErrorDetails details = EmptyDetails.INSTANCE;
        ApiError apiError = buildApiError(errorCode, details);
        logException(apiError, ex, request);

        return new ResponseEntity<>(apiError, errorCode.getHttpStatus());
    }

    private ApiError buildApiError(ErrorCode errorCode, ApiErrorDetails details) {
        return apiErrorFactory.create(errorCode, details);
    }

    private void logException(ApiError apiError, Exception exception, HttpServletRequest request) {
        apiErrorLogger.logError(apiError, exception, request);
    }
}
