package com.example.parkinglotlld.service;

import com.example.parkinglotlld.model.ParkingFloor;

import java.util.TreeMap;

public class FloorStratergyLeastCapacity implements FloorStrategy {
    TreeMap<Integer, ParkingFloor> floor = new TreeMap<>();


    @Override
    public void addFloor(ParkingFloor floor) {
        this.floor.put(floor.getCapacity(), floor);
    }

    @Override
    public void removeFloor(ParkingFloor floor) {
        this.floor.remove(floor.getCapacity(), floor);
    }

    @Override
    public ParkingFloor getFloor() {
        return this.floor.firstEntry().getValue();
    }
}
