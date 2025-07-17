package org.example.Exception;

import org.springframework.http.HttpStatus;

public class IncorrectPasswordException extends ApiException{

    public IncorrectPasswordException(String message) {
        super(message, HttpStatus.UNAUTHORIZED, "Incorrect password");
    }

}
