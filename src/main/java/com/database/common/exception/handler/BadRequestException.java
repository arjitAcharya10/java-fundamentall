package com.database.common.exception.handler;

public class BadRequestException extends RuntimeException { //unchecked exception
    public BadRequestException(String message) {
        super(message);
    }
}
