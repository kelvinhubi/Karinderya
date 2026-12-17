package com.karinderya.KarinderyaApi.exceptions;

import org.springframework.http.HttpStatus;

public class ApiErrorResponse {
    private String message;
    private int errorId;
    
    public ApiErrorResponse(HttpStatus status, String message){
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
