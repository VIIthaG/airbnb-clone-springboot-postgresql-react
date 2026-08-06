package com.V2thaG.projects.airBnbApp.controller;

import com.V2thaG.projects.airBnbApp.dto.HotelDTO;
import com.V2thaG.projects.airBnbApp.service.HotelService;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/admin/hotels")
@Slf4j
public class HotelController {

    private final HotelService hotelService;

    @PostMapping
    public ResponseEntity<HotelDTO> createHotel(@RequestBody HotelDTO hotelDTO) {
        log.info("Attempting to create a hotel with name {}", hotelDTO.getName());
        HotelDTO hotel = hotelService.createNewHotel(hotelDTO);
        return new ResponseEntity<> ( hotel, HttpStatus.CREATED);
    }

    @GetMapping("/{hotelId}")
    public ResponseEntity<HotelDTO> getHotelById(@PathVariable Long hotelId ) {
        log.info("Attempting to get hotel with id {}", hotelId);
        HotelDTO hotelDTO = hotelService.getHotelById(hotelId);
        return ResponseEntity.ok(hotelDTO);
    }

    @GetMapping
    public ResponseEntity<List<HotelDTO>> getAllHotels() {
        log.info("Attempting to get all hotels");

        List<HotelDTO> allHotels = hotelService.getAllHotels();

        return ResponseEntity.ok(allHotels);
    }

    @PutMapping("/{hotelId}")
    public ResponseEntity<HotelDTO> updateHotelById(@PathVariable Long hotelId, @RequestBody HotelDTO hotelDTO) {
        log.info("Attempting to update hotel with id {}", hotelId);
        HotelDTO hotel = hotelService.updateHotelById(hotelId, hotelDTO);
        return ResponseEntity.ok(hotel);
    }

    @DeleteMapping("/{hotelId}")
    public ResponseEntity<HotelDTO> deleteHotelById(@PathVariable Long hotelId) {
        log.info("Attempting to delete hotel with id {}", hotelId);
        hotelService.deleteHotelById(hotelId);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{hotelId}")
    public ResponseEntity<HotelDTO> activateHotelById(@PathVariable Long hotelId) {
        log.info("Attempting to activate hotel with id {}", hotelId);
        hotelService.activateHotelById(hotelId);
        return ResponseEntity.noContent().build();
    }

}
