package com.example.parkinglotlld.model;


import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ParkingSpot {
    private int id;
    private VehicleType vehicleType;
    private VehicleDetails vehicleDetails;
}
