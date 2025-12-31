package com.ey.user_service.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.lang.reflect.Type;

@Entity
@Table(name = "User_Info")
public class User {

    @Id
    @Column(name = "user_id")
//    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer userId;

    @Column(name = "user_name")
    @NotEmpty(message = "Name Must not be Empty and NULL")
    private String name;

    @Column(name = "user_email")
    @Email
    private String email;

    @Column(name = "user_mobil_no")
    @NotEmpty(message = " MobileNo Must not be Empty and NULL")
    private String mobileNo;

    @Column(name = "user_address")
    @Embedded
    private Address address;

    @Column(name = "user_age")
    @Min(value=18, message = "Minimum  age 18")
    @Max(value=60, message = "Maximum  age 60")
    private int age;

    @Column(name = "user_dob")
    @NotEmpty(message = "Must not be Empty and NULL")
    private String dob;

    @Enumerated(EnumType.STRING)
    private Gender gender;

    private String password;

    public User(Integer userId, String name, String email, String mobileNo, Address address, int age, String dob, Gender gender,String password) {
        this.userId = userId;
        this.name = name;
        this.email = email;
        this.mobileNo = mobileNo;
        this.address = address;
        this.age = age;
        this.dob = dob;
        this.gender = gender;
        this.password = password;
    }

    public User() {
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public Gender getGender() {
        return gender;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

    public String getDob() {
        return dob;
    }

    public void setDob(String dob) {
        this.dob = dob;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    public String getMobileNo() {
        return mobileNo;
    }

    public void setMobileNo(String mobileNo) {
        this.mobileNo = mobileNo;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
