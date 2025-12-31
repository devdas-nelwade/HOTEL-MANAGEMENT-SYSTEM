package com.ey.hotel_service.controller;

import com.ey.hotel_service.entity.Hotel;
import com.ey.hotel_service.service.HotelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class HotelController {

    @Autowired
    HotelService hotelService;

    @PostMapping("/save")
    public ResponseEntity<String> saveHotel( @RequestBody Hotel hotel){
        System.out.println(hotel);
        hotelService.saveHotel(hotel);
        return ResponseEntity.status(201).body("User created sucessfully");
    }

    @GetMapping("/getHotel/{hotelId}")
    public ResponseEntity<Hotel> getHotel(@PathVariable Integer hotelId){
        Hotel hotel = hotelService.getHotel(hotelId);
        return ResponseEntity.status(200).body(hotel);
    }

    @GetMapping("/getAllhotels")
    public ResponseEntity<List<Hotel>> getAllHotels(){
        List<Hotel> hotels = hotelService.getAllHotels();
        return ResponseEntity.status(200).body(hotels);
    }

    @DeleteMapping("/delete/{hotelId}")
    public ResponseEntity<String> deleteHotel(@PathVariable Integer hotelId){
        hotelService.deleteHotel(hotelId);
        return ResponseEntity.status(200).body("Hotel deleted sucessfully");
    }


}
