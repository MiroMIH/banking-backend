package com.mybank.banking_backend.banking.auth.exception;

public class PmoException extends RuntimeException {
    private final ErrorCode errorCode;

    public PmoException(String message, ErrorCode errorCode) {
        super(message);
        this.errorCode = errorCode;
    }

    public ErrorCode getErrorCode() {
        return errorCode;
    }
}
