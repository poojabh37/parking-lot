package org.example.parkinglot.dto;

import lombok.Data;
import org.example.parkinglot.enums.ParkingSlotType;
import org.example.parkinglot.enums.VehicleType;
import org.example.parkinglot.exception.SlotAlreadyOccupiedException;
import org.example.parkinglot.exception.VehicleNotSupportedForSlotException;

import java.util.Objects;

@Data
public class ParkingSlot {

    private final Integer slotId;
    private final ParkingSlotType slotType;
    private Vehicle vehicle;

    public ParkingSlot(int slotId, ParkingSlotType slotType) {
        this.slotId = slotId;
        this.slotType = slotType;
    }

    public synchronized void park(Vehicle vehicle) throws SlotAlreadyOccupiedException {
        if (isOccupied()) {
            throw new SlotAlreadyOccupiedException(String.format("Parking slot already occupied, slotId=%s", slotId));
        }
        validateVehicle(vehicle);
        this.vehicle = vehicle;
    }

    private void validateVehicle(Vehicle vehicle) {
        Objects.requireNonNull(vehicle);
        if (!canFitVehicle(vehicle.getVehicleType())) {
            throw new VehicleNotSupportedForSlotException(String.format("Vehicle not supported for parking slot, slotType=%s, vehicleType=%s",
                    slotType, vehicle.getVehicleType()));
        }
    }

    public boolean canFitVehicle(VehicleType vehicleType) {
        return switch (vehicleType) {
            case BIKE -> true; //can fit anywhere
            case CAR -> slotType == ParkingSlotType.MEDIUM || slotType == ParkingSlotType.LARGE;
            case TRUCK -> slotType == ParkingSlotType.LARGE;
        };
    }

    public synchronized void unpark() {
        if (!isOccupied()) {
            throw new IllegalStateException(
                    String.format("Attempt to unpark an empty slot, slotId=%s", slotId));
        }
        this.vehicle = null;
    }

    public boolean isOccupied() {
        return vehicle != null;
    }

}
