package com.ey.hotel_service.entity;

import jakarta.persistence.Embeddable;

@Embeddable
public class Address {
    private String city;
    private String pincode;
    private String district;
    private String state;

    public Address(String city, String pincode, String district, String state) {
        this.city = city;
        this.pincode = pincode;
        this.district = district;
        this.state = state;
    }

    public Address() {
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getPincode() {
        return pincode;
    }

    public void setPincode(String pincode) {
        this.pincode = pincode;
    }

    public String getDistrict() {
        return district;
    }

    public void setDistrict(String district) {
        this.district = district;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }
}
