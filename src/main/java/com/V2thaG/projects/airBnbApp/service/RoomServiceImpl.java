package com.V2thaG.projects.airBnbApp.service;

import com.V2thaG.projects.airBnbApp.dto.HotelDTO;
import com.V2thaG.projects.airBnbApp.dto.RoomDTO;
import com.V2thaG.projects.airBnbApp.entity.Hotel;
import com.V2thaG.projects.airBnbApp.entity.Room;
import com.V2thaG.projects.airBnbApp.exception.ResourceNotFoundException;
import com.V2thaG.projects.airBnbApp.repository.HotelRepository;
import com.V2thaG.projects.airBnbApp.repository.RoomRepository;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;


@Slf4j
@RequiredArgsConstructor
@Service
public class RoomServiceImpl implements RoomService {


    private final RoomRepository roomRepository;
    private final ModelMapper modelMapper;
    private final HotelRepository hotelRepository;
    private final InventoryService inventoryService;

    @Override
    public RoomDTO createNewRoom(Long hotelId, RoomDTO roomDTO) {
        log.info("Creating room  in hotel with id: {} ", hotelId);

        Hotel hotel = hotelRepository.findById(hotelId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Hotel with id " + hotelId + " was not found"));

        Room room = modelMapper.map(roomDTO, Room.class);
        room.setHotel(hotel);

        room = roomRepository.save(room);

        if(hotel.getActive()){
            inventoryService.initializeRoomForAYear(room);
        }

            return modelMapper.map(room, RoomDTO.class);



     }

    @Override
    public List<RoomDTO> getAllRoomsInHotel(Long hotelId) {
        log.info("Getting all rooms in hotel with id: {} ", hotelId);
        Hotel hotel = hotelRepository.findById(hotelId)
                .orElseThrow(()-> new ResourceNotFoundException("Hotel with id " + hotelId + " was not found"));

        return hotel.getRooms()
                .stream()
                .map( (element) -> modelMapper.map(element,RoomDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public RoomDTO getRoomById(Long roomId) {
        log.info("Getting room with id: {} ", roomId);
        Room room = roomRepository.findById(roomId)
                .orElseThrow(()-> new ResourceNotFoundException("Room with id " + roomId + " was not found"));
        return modelMapper.map(room, RoomDTO.class);
    }

    @Override
    public void deleteRoomById(Long roomId) {

        Room room = roomRepository.findById(roomId)
                .orElseThrow(()-> new ResourceNotFoundException("Room with id " + roomId + " was not found"));
        inventoryService.deleteFutureInventories(room);
        roomRepository.deleteById(roomId);

    }
}
