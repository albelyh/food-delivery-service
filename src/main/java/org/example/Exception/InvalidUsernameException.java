package org.example.Exception;

import org.springframework.http.HttpStatus;

public class InvalidUsernameException extends ApiException{
    public InvalidUsernameException(String message) {
        super(message, HttpStatus.NOT_ACCEPTABLE, "ALREADY EXISTS");
    }
}
