package com.example.parkinglotlld.service;

import org.springframework.stereotype.Component;

import java.util.TreeSet;

@Component
public class SpotStratergyNearestParking implements SpotStrategy {
    private final TreeSet<Integer> openSlot = new TreeSet<>();

    @Override
    public void addSlot(int slot) {
        openSlot.add(slot);
    }

    @Override
    public void removeSlot(int slot) {
        openSlot.remove(slot);
    }

    @Override
    public int getOpenSlot() {
        return openSlot.first();
    }
}
