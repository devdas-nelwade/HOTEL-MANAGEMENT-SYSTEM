package com.ey.hotel_service.exception;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(HotelAlreadyExist.class)
    public String hotelAlreadyExistException(HotelAlreadyExist hotelAlreadyExist){
        String message = hotelAlreadyExist.getMessage();
        return message;
    }

    @ExceptionHandler(HotelNotFoundException.class)
    public String hotelNotFoundException(HotelNotFoundException hotelNotFoundException){
        String message = hotelNotFoundException.getMessage();
        return message;
    }
}
