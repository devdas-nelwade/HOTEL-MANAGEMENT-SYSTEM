package com.ey.room_service.service;

import com.ey.room_service.dto.RoomResponseDTO;
import com.ey.room_service.entity.Room;

import java.util.List;

public interface RoomService {

    public void saveRoom(Room room);
    public RoomResponseDTO getRoomWithHotel(Long roomId);
    public List<Room> getRoomByHotelId(Integer hotelId);
    public Room getRoomById(Long roomId);

}
