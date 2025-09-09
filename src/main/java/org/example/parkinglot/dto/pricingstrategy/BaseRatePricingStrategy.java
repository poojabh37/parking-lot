package org.example.parkinglot.dto.pricingstrategy;

import org.example.parkinglot.dto.EntryTicket;
import org.example.parkinglot.enums.VehicleType;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Objects;

public class BaseRatePricingStrategy implements PricingStrategy {

    @Override
    public double calculateFare(EntryTicket entryTicket) {
        Objects.requireNonNull(entryTicket);
        VehicleType vehicleType = entryTicket.getVehicle().getVehicleType();
        int hoursParked = getParkingHours(entryTicket.getEntryTime());
        return vehicleType.getFarePerHour() * hoursParked;
    }

    private int getParkingHours(LocalDateTime entryTime) {
        LocalDateTime exitTime = LocalDateTime.now();
        Duration duration = Duration.between(entryTime, exitTime);
        int hours = (int) duration.toHours();
        return hours == 0 ? 1 : hours;
    }
}
