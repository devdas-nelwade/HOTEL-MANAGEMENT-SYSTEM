package com.ey.Auth_service.exception;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(InvalidCredentialsException.class)
    public String invalidCredentialsException(InvalidCredentialsException invalidCredentialsException){
       String message = invalidCredentialsException.getMessage();
       return message;
    }
}
