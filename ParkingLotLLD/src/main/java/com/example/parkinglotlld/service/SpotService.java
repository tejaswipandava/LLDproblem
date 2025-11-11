package com.example.parkinglotlld.service;

import com.example.parkinglotlld.model.ParkingFloor;
import com.example.parkinglotlld.model.ParkingLot;

public class SpotService {

    private SpotStrategy spotStrategy;

    public SpotService(ParkingFloor floor, SpotStrategy spotStrategy) {
        this.spotStrategy = spotStrategy;

        for (int i = 0; i <= floor.getCapacity(); i++) {
            this.spotStrategy.addSlot(i);
        }
    }

    public Integer getOpenSlot() {
        return spotStrategy.getOpenSlot();
    }

    public void removeSlot(int slot) {
        spotStrategy.removeSlot(slot);
    }

    public void addSlot(int slot) {
        spotStrategy.addSlot(slot);
    }
}
