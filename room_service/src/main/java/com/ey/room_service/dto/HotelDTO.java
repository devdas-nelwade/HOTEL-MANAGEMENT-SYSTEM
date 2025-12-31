package com.ey.room_service.dto;

import lombok.*;

public class HotelDTO {
    private Integer hotelId;
    private String hotelName;
    private Address address;
    private String ratings;

    public HotelDTO(Integer hotelId, String hotelName, Address address, String ratings) {
        this.hotelId = hotelId;
        this.hotelName = hotelName;
        this.address = address;
        this.ratings = ratings;
    }

    public Integer getHotelId() {
        return hotelId;
    }

    public void setHotelId(Integer hotelId) {
        this.hotelId = hotelId;
    }

    public String getHotelName() {
        return hotelName;
    }

    public void setHotelName(String hotelName) {
        this.hotelName = hotelName;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    public String getRatings() {
        return ratings;
    }

    public void setRatings(String ratings) {
        this.ratings = ratings;
    }

    public HotelDTO() {
    }
}
