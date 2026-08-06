package com.V2thaG.projects.airBnbApp.repository;

import com.V2thaG.projects.airBnbApp.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoomRepository extends JpaRepository<Room, Long> {
}