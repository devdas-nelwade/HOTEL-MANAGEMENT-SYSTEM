package com.ey.room_service.dto;

import com.ey.room_service.entity.Room;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;



public class RoomResponseDTO {
    private Room room;
    private HotelDTO hotelDTO;

    public Room getRoom() {
        return room;
    }

    public void setRoom(Room room) {
        this.room = room;
    }

    public HotelDTO getHotelDTO() {
        return hotelDTO;
    }

    public void setHotelDTO(HotelDTO hotelDTO) {
        this.hotelDTO = hotelDTO;
    }

    public RoomResponseDTO() {
    }

    public RoomResponseDTO(Room room, HotelDTO hotelDTO) {
        this.hotelDTO = hotelDTO;
        this.room = room;
    }

}
