package com.pomato.exception;

public class PhoneNoAlreadyExistsException extends RuntimeException {
    public PhoneNoAlreadyExistsException(String message){
        super(message);
    }
}
