package org.example.parkinglot.dto.pricingstrategy.ratemultiplier;

import org.example.parkinglot.dto.EntryTicket;
import org.example.parkinglot.dto.ParkingLot;

import java.util.Objects;

public class OccupancySurgeMultiplier implements RateMultiplier {

    private static final double SURGE_MULTIPLIER = 1.5;
    private static final double SURGE_THRESHOLD = 0.8;
    private final ParkingLot parkingLot;

    public OccupancySurgeMultiplier(ParkingLot parkingLot) {
        this.parkingLot = parkingLot;
    }

    @Override
    public double getMultiplier(EntryTicket entryTicket) {
        Objects.requireNonNull(entryTicket);
        if (parkingLot.getOccupancyRate() < SURGE_THRESHOLD) {
            return 1;
        }
        return SURGE_MULTIPLIER;
    }
}
