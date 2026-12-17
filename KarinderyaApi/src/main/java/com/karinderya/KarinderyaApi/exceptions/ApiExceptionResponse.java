package com.karinderya.KarinderyaApi.exceptions;

import org.springframework.http.HttpStatus;

public abstract class ApiExceptionResponse extends RuntimeException {
    private int errorId;
    private String message;

    public ApiExceptionResponse(HttpStatus status, String message) {
        super(message);
        this.errorId = status.value();
        this.message = message;
    }

    public int getErrorId() {
        return errorId;
    }

    public String getMessage() {
        return message;
    }
}
