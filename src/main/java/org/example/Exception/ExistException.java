package org.example.Exception;

import org.springframework.http.HttpStatus;

public class ExistException extends ApiException{
    public ExistException(String message) {
        super(message, HttpStatus.NOT_ACCEPTABLE, "ALREADY EXISTS");
    }
}
