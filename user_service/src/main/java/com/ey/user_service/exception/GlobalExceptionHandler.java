package com.ey.user_service.exception;

import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public Map<String, String> methodArgumentNotValidException(MethodArgumentNotValidException ex){

        BindingResult bindingResult = ex.getBindingResult();
        Map<String, String> errors = new HashMap<String, String>();

        List<FieldError> fieldErrors = bindingResult.getFieldErrors();

        for (FieldError fieldError : fieldErrors) {
            errors.put(fieldError.getField(), fieldError.getDefaultMessage());
        }

        return errors;
    }

    @ExceptionHandler(UserAlreadyExistException.class)
    public String userAlreadyExistException(UserAlreadyExistException userAlreadyExistException){
        String message = userAlreadyExistException.getMessage();
        return message;
    }

    @ExceptionHandler(UserNotExistException.class)
    public String userNotExistException(UserNotExistException userNotExistException){
        String message = userNotExistException.getMessage();
        return message;
    }
}
