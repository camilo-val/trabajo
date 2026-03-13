package com.atuendos.exception;

public class DataAccessException extends AppException {
    public DataAccessException(String message, Throwable cause) {
        super(message);
        initCause(cause);
    }
}
