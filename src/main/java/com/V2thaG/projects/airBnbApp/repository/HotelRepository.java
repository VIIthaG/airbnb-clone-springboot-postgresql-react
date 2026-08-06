package com.V2thaG.projects.airBnbApp.repository;

import com.V2thaG.projects.airBnbApp.entity.Hotel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HotelRepository extends JpaRepository<Hotel, Long> {
    Long id(Long id);
}