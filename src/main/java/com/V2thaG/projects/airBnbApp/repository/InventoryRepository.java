package com.V2thaG.projects.airBnbApp.repository;

import com.V2thaG.projects.airBnbApp.entity.Inventory;
import com.V2thaG.projects.airBnbApp.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;

public interface InventoryRepository extends JpaRepository<Inventory, Long> {


    void deleteByDateAfterAndRoom(LocalDate date, Room room);
}