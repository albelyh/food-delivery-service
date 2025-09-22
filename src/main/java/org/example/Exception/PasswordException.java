package org.example.Exception;

import org.springframework.http.HttpStatus;

public class PasswordException extends ApiException{
    public PasswordException(String message, HttpStatus status, String errorCode) {
        super(message, status, errorCode);
    }
}
