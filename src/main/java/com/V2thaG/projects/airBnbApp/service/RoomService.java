package com.V2thaG.projects.airBnbApp.service;

import com.V2thaG.projects.airBnbApp.dto.RoomDTO;

import java.util.List;

public interface RoomService {

    RoomDTO createNewRoom (Long hotelId, RoomDTO roomDTO);

    List<RoomDTO> getAllRoomsInHotel( Long hotelId);

    RoomDTO getRoomById( Long roomId);

    void deleteRoomById( Long roomId);
}
