package com.mybank.banking_backend.banking.auth.exception;

import org.springframework.http.HttpStatus;

public enum ErrorCode {
    USERNAME_EXISTS(HttpStatus.BAD_REQUEST),
    ROLE_NOT_FOUND(HttpStatus.NOT_FOUND),
    INVALID_CREDENTIALS(HttpStatus.UNAUTHORIZED),
    ACCESS_DENIED(HttpStatus.FORBIDDEN),
    INTERNAL_ERROR(HttpStatus.INTERNAL_SERVER_ERROR);

    private final HttpStatus httpStatus;

    ErrorCode(HttpStatus httpStatus) {
        this.httpStatus = httpStatus;
    }

    public HttpStatus getHttpStatus() {
        return httpStatus;
    }
}
