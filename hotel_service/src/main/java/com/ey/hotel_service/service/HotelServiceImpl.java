package com.ey.hotel_service.service;

import com.ey.hotel_service.entity.Hotel;
import com.ey.hotel_service.exception.HotelAlreadyExist;
import com.ey.hotel_service.exception.HotelNotFoundException;
import com.ey.hotel_service.repository.HotelRepo;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class HotelServiceImpl  implements HotelService{

    private HotelRepo hotelRepo;

    public HotelServiceImpl(HotelRepo hotelRepo){
        this.hotelRepo = hotelRepo;
    }

    @Override
    public void saveHotel(Hotel hotel) {
//       Boolean exist =  hotelRepo.existsById(hotel.getHotelId());
//         if (exist) {
//            throw new HotelAlreadyExist("Hotel with id "+hotel.getHotelId()+ "already exist");
//        }
        hotelRepo.save(hotel);
    }

    @Override
    public Hotel getHotel(Integer hotelId) {
        Optional<Hotel> oHotel = hotelRepo.findById(hotelId);

        if(!oHotel.isPresent()){
            throw new HotelNotFoundException("Hotel with id  "+hotelId+ "not found");
        }
        Hotel hotel = oHotel.get();

        return hotel;
    }

    @Override
    public List<Hotel> getAllHotels() {

        List<Hotel> hotels = hotelRepo.findAll();
        return hotels;

    }

    @Override
    public void deleteHotel(Integer hotelId) {
        Boolean existance = hotelRepo.existsById(hotelId);
        if(!existance){
            throw new HotelNotFoundException("hotel with id "+hotelId+"hotel found" );
        }

        hotelRepo.deleteById(hotelId);

    }

    @Override
    public Hotel updateHotel(Integer hotelId, Hotel hotel) {
        return null;
    }
}
