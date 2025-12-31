package com.ey.room_service.service;

import com.ey.room_service.dto.HotelDTO;
import com.ey.room_service.dto.RoomResponseDTO;
import com.ey.room_service.entity.Room;
import com.ey.room_service.repository.RoomRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Optional;

@Service
public class RoomServiceImpl implements RoomService{

    @Autowired
    RoomRepository roomRepository;

    @Autowired
    RestTemplate restTemplate;

    @Value("${hotel.service.url}")
    private String hotelServiceUrl;


    @Override
    public void saveRoom(Room room) {
        roomRepository.save(room);
    }

    @Override
    public RoomResponseDTO getRoomWithHotel(Long roomId) {
       Optional<Room> oRoom =  roomRepository.findById(roomId);
       Room room = oRoom.get();
       Integer hotelId = room.getHotelId();

      HotelDTO hotel =  restTemplate.getForObject(hotelServiceUrl+hotelId, HotelDTO.class);

      return new RoomResponseDTO(room,hotel);

    }

    @Override
    public List<Room> getRoomByHotelId(Integer hotelId) {
        List<Room> rooms = roomRepository.findByHotelId(hotelId);
        return rooms;
    }

    @Override
    public Room getRoomById(Long roomId) {
       Optional<Room> oRoom =  roomRepository.findById(roomId);
       Room room = oRoom.get();
        return room;
    }
}
