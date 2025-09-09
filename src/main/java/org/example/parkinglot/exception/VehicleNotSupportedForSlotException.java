package org.example.parkinglot.exception;

public class VehicleNotSupportedForSlotException extends RuntimeException {

    public VehicleNotSupportedForSlotException(String message) {
        super(message);
    }
}
