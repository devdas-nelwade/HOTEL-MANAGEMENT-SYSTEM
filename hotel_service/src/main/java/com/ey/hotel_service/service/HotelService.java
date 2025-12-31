package com.ey.hotel_service.service;

import com.ey.hotel_service.entity.Hotel;

import java.util.List;

public interface HotelService {
    public void saveHotel(Hotel hotel);
    public Hotel getHotel(Integer hotelId);
    public List<Hotel> getAllHotels();
    public void deleteHotel(Integer hotelId);
    public Hotel updateHotel(Integer hotelId,Hotel hotel);
}
