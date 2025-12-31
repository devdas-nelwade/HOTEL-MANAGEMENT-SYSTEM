package com.ey.user_service.entity;

import jakarta.persistence.Embeddable;
import lombok.*;

@Embeddable
public class Address {
    private String city;
    private String pinCode;
    private String district;
    private String state;

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getPinCode() {
        return pinCode;
    }

    public void setPinCode(String pinCode) {
        this.pinCode = pinCode;
    }

    public String getDistrict() {
        return district;
    }

    public void setDistrict(String district) {
        this.district = district;
    }

    public Address(String district, String pinCode, String city, String state) {
        this.district = district;
        this.pinCode = pinCode;
        this.city = city;
        this.state = state;
    }

    public Address() {
    }
}
