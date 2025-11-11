package com.example.parkinglotlld.model;

import com.example.parkinglotlld.service.SpotStrategy;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class ParkingFloor {
    private int floorId;
    private int capacity;
    private List<ParkingSpot> occupiedParkingSpots;
    private ParkingLotStatus status;
}
