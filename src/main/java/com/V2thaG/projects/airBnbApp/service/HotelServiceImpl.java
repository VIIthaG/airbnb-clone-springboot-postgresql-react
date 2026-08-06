package com.V2thaG.projects.airBnbApp.service;


import com.V2thaG.projects.airBnbApp.dto.HotelDTO;
import com.V2thaG.projects.airBnbApp.entity.Hotel;
import com.V2thaG.projects.airBnbApp.entity.Room;
import com.V2thaG.projects.airBnbApp.exception.ResourceNotFoundException;
import com.V2thaG.projects.airBnbApp.repository.HotelRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
@AllArgsConstructor
public class HotelServiceImpl implements HotelService{

    private final HotelRepository hotelRepository;
    private final ModelMapper modelMapper;
    private final InventoryService inventoryService;



    @Override
    public HotelDTO createNewHotel(HotelDTO hotelDTO) {
        log.info("creating a new hotel with name {}", hotelDTO.getName());
        Hotel hotel = modelMapper.map(hotelDTO,Hotel.class);
        hotel.setActive(false);
        hotel= hotelRepository.save(hotel);
        log.info("Created a new hotel with id {}", hotel.getId());
        return modelMapper.map(hotel,HotelDTO.class);
    }

    @Override
    public HotelDTO getHotelById(Long id) {
        log.info("getting hotel with id {}", id);
        Hotel hotel =  hotelRepository.findById(id).orElseThrow(()->new ResourceNotFoundException( "Hotel not found with the id: "+ id ));
        return modelMapper.map(hotel, HotelDTO.class);
    }

    @Override
    public List<HotelDTO> getAllHotels() {
        log.info("Getting all hotels");

        List<Hotel> hotels = hotelRepository.findAll();

        return hotels.stream()
                .map(hotel -> modelMapper.map(hotel, HotelDTO.class))
                .toList();
    }

    @Override
    @Transactional
    public void activateHotelById(Long id) {
        log.info("activating hotel with id {}", id);
        Hotel hotel = hotelRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("The hotel with id"+ id + " was not found"));
        hotel.setActive(true);


        for( Room room : hotel.getRooms()){
            inventoryService.initializeRoomForAYear(room);
        }

    }

    @Override
    public HotelDTO updateHotelById(Long id, HotelDTO hotelDTO) {
        log.info("Updating hotel with id {}", id);
        Hotel hotel = hotelRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("The hotel with id"+ id + " was not found"));
        modelMapper.map(hotelDTO, hotel);
        hotel.setId(id);
        hotel = hotelRepository.save(hotel);
        return modelMapper.map(hotel, HotelDTO.class);

    }

    @Override
    @Transactional
    public void deleteHotelById(Long id ){
        Hotel hotel = hotelRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("The hotel with id"+ id + " was not found"));
        hotelRepository.deleteById(id);
        for( Room room : hotel.getRooms()){
            inventoryService.deleteFutureInventories(room);
        }

    }
}
