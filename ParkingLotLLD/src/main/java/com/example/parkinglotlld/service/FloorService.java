package com.example.parkinglotlld.service;

import com.example.parkinglotlld.model.ParkingFloor;
import com.example.parkinglotlld.model.ParkingLot;

import java.util.HashMap;
import java.util.Map;

public class FloorService {

    private FloorStrategy floorStrategy;
    private Map<Integer, SpotService> spotServiceMap = new HashMap<>();

    public FloorService(ParkingLot parkingLot, FloorStrategy floorStrategy) {
        this.floorStrategy = floorStrategy;

        for (ParkingFloor floor : parkingLot.parkingFloors) {
            this.floorStrategy.addFloor(floor);
            SpotService floorSpotStrategy = new SpotService(floor, new SpotStratergyNearestParking());
            spotServiceMap.put(floor.getFloorId(), floorSpotStrategy);
        }
    }

    public Integer getFloorSlot() {
        ParkingFloor floor = floorStrategy.getFloor();
        return spotServiceMap.get(floor.getFloorId()).getOpenSlot();
    }

    public void removeFloor(ParkingFloor parkingFloor) {
        floorStrategy.removeFloor(parkingFloor);
    }

    public void addFloor(ParkingFloor parkingFloor) {
        floorStrategy.addFloor(parkingFloor);
    }

    public SpotService getSpotStrategy(Integer floorId) {
        return spotServiceMap.get(floorId);
    }
}
