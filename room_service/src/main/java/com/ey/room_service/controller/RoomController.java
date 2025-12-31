package com.ey.room_service.controller;

import com.ey.room_service.dto.RoomResponseDTO;
import com.ey.room_service.entity.Room;
import com.ey.room_service.service.RoomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api")
public class RoomController {

    @Autowired
    RoomService roomService;

    @PostMapping("/save")
    public ResponseEntity<String> saveRoom(@RequestBody Room room){
        roomService.saveRoom(room);
        return ResponseEntity.status(201).body("Room saved sucessfully");
    }


    @GetMapping(value = "/{roomId}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<RoomResponseDTO> getRooms(@PathVariable Long roomId){
        RoomResponseDTO roomResponseDTO = roomService.getRoomWithHotel(roomId);
        return ResponseEntity.status(200).body(roomResponseDTO);
    }

    @GetMapping("/getRoomByHotel/{hotelId}")
    public ResponseEntity<List<Room>> getRoms(@PathVariable Integer hotelId){
      List<Room> rooms = roomService.getRoomByHotelId(hotelId);
      return ResponseEntity.status(200).body(rooms);
    }

}
