package com.example.parkinglotlld.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Gate {
    private int id;
    private ParkingLotStatus status;
    private GateType gateType;
}
