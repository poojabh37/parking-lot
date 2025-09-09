package org.example.parkinglot.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum VehicleType {

    BIKE(10),
    CAR(20),
    TRUCK(50);

    private final int farePerHour;
}
