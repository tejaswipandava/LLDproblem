package com.example.parkinglotlld.service;

import com.example.parkinglotlld.model.ParkingFloor;

public interface SpotStrategy {
    void addSlot(int slot);

    void removeSlot(int slot);

    int getOpenSlot();
}
