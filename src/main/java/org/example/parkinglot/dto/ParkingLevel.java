package org.example.parkinglot.dto;

import lombok.Data;
import org.example.parkinglot.enums.VehicleType;
import org.example.parkinglot.exception.SlotAlreadyOccupiedException;

import java.util.List;
import java.util.Optional;

@Data
public class ParkingLevel {

    private final Integer levelNumber;
    private final List<ParkingSlot> parkingSlots;

    public Optional<ParkingSlot> findAndPark(Vehicle vehicle) {
        for (ParkingSlot slot : parkingSlots) {
            if (isAvailable(slot, vehicle.getVehicleType())) {
                try {
                    slot.park(vehicle);
                    return Optional.of(slot);
                } catch (SlotAlreadyOccupiedException e) {
                    System.out.println(e.getMessage() + ", Retrying");
                }
            }
        }
        return Optional.empty();
    }

    private boolean isAvailable(ParkingSlot slot, VehicleType vehicleType) {
        return !slot.isOccupied() && slot.canFitVehicle(vehicleType);
    }

}
