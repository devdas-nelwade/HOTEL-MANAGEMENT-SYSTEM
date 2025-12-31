package com.ey.hotel_service.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "hotel_details")
public class Hotel {

    @Id
    @Column(name = "hotel_id")
    private Integer hotelId;
    @Column(name = "hotel_name")
    private String hotelName;
    @Embedded
    private Address address;
    @Column(name = "hotel_ratings")
    private String ratings;

    public Hotel(Integer hotelId, String ratings, Address address, String hotelName) {
        this.hotelId = hotelId;
        this.ratings = ratings;
        this.address = address;
        this.hotelName = hotelName;
    }

    public Hotel() {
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

    @Override
    public String toString() {
        return "Hotel{" +
                "hotelId=" + hotelId +
                ", hotelName='" + hotelName + '\'' +
                ", address=" + address +
                ", ratings='" + ratings + '\'' +
                '}';
    }
}
