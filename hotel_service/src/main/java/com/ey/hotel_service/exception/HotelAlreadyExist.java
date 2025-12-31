package com.ey.hotel_service.exception;

public class HotelAlreadyExist  extends RuntimeException{
    public HotelAlreadyExist(String message) {
        super(message);
    }
}
