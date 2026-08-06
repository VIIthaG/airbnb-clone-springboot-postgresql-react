package com.V2thaG.projects.airBnbApp.service;

import com.V2thaG.projects.airBnbApp.entity.Room;

public interface InventoryService {

    void initializeRoomForAYear( Room room);

    void deleteFutureInventories(Room room);
}
