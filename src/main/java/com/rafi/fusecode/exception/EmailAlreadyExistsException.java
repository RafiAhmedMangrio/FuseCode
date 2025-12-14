package com.rafi.fusecode.exception;

public class EmailAlreadyExistsException extends RuntimeException {
    public EmailAlreadyExistsException(String email){
        super("Duplicate email found : "+email);
    }
}
