package org.example.Exception;

import org.springframework.http.HttpStatus;

public class NotFoundException extends ApiException {
    public static final String NOT_FOUND = "not found";

    public NotFoundException(String message) {
        super(message, HttpStatus.NOT_FOUND, "NOT_FOUND");
    }

    public static NotFoundException entityNotFound(String text, Long id) {
        return new NotFoundException(text + " with id " + id + " " + NOT_FOUND);
    }

}