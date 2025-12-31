package com.ey.user_service.dto;

import com.ey.user_service.entity.Address;

public class UserDto {
    private String name;
    private String email;
    private Address address;

    public UserDto(String name, String email, Address address) {
        this.name = name;
        this.email = email;
        this.address = address;
    }

    public UserDto() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }
}
