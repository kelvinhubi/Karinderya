package com.karinderya.KarinderyaApi.exceptions;

import org.springframework.http.HttpStatus;

public class AccountNotFoundException extends ApiExceptionResponse {
    public AccountNotFoundException(String message) {
        super(HttpStatus.NOT_FOUND, message);
    }
}
