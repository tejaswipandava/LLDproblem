package com.example.parkinglotlld.service;

import com.example.parkinglotlld.model.ParkingFloor;

public interface FloorStrategy {
    void addFloor(ParkingFloor floor);
    void removeFloor(ParkingFloor floor);

    ParkingFloor getFloor();
}
