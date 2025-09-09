package org.example.parkinglot.dto;

import lombok.Data;
import org.example.parkinglot.enums.VehicleType;

import java.util.Objects;

@Data
public class Vehicle {

    private final String licensePlate;
    private final VehicleType vehicleType;

    public Vehicle(String licensePlate, VehicleType vehicleType) {
        Objects.requireNonNull(licensePlate);
        Objects.requireNonNull(vehicleType);
        this.licensePlate = licensePlate;
        this.vehicleType = vehicleType;
    }
}
