package com.V2thaG.projects.airBnbApp.service;

import com.V2thaG.projects.airBnbApp.dto.HotelDTO;
import com.V2thaG.projects.airBnbApp.entity.Hotel;
import java.util.List;

public interface HotelService {

     HotelDTO createNewHotel(HotelDTO hotelDTO);

     HotelDTO getHotelById(Long id );

     HotelDTO updateHotelById(Long id, HotelDTO hotelDTO);

     void deleteHotelById(Long id);

     void activateHotelById(Long id);

     List<HotelDTO> getAllHotels();
}
