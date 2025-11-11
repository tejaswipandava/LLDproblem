package com.example.parkinglotlld.service;

import com.example.parkinglotlld.model.ParkingFloor;
import com.example.parkinglotlld.model.ParkingLot;
import com.example.parkinglotlld.model.VehicleDetails;


public class ParkingLotService {
    private ParkingLot parkingLot;
    private FloorService floorService;

    public ParkingLotService(ParkingLot parkingLot) {
        this.parkingLot = parkingLot;
        this.floorService = new FloorService(parkingLot, new FloorStratergyLeastCapacity());
    }

    public void park(VehicleDetails vehicle) {
        Integer slot = floorService.getFloorSlot();

    }

    public void unpark() {
    }
}
