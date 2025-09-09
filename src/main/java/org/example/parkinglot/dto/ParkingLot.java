package org.example.parkinglot.dto;

import lombok.Data;
import org.example.parkinglot.dto.pricingstrategy.PricingStrategy;
import org.example.parkinglot.exception.InvalidEntryTicketException;
import org.example.parkinglot.exception.ParkingLotFullException;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Data
public class ParkingLot {

    private final List<ParkingLevel> parkingLevels;
    private final Map<EntryTicket, ParkingSlot> entryTicketToParkingSlot = new ConcurrentHashMap<>();
    private final PricingStrategy pricingStrategy;

    public ParkingLot(List<ParkingLevel> parkingLevels, PricingStrategy pricingStrategy) {
        Objects.requireNonNull(parkingLevels);
        Objects.requireNonNull(pricingStrategy);
        this.parkingLevels = parkingLevels;
        this.pricingStrategy = pricingStrategy;
    }

    public EntryTicket parkVehicle(Vehicle vehicle) {
        Objects.requireNonNull(vehicle);
        ParkingSlot parkingSlot = park(vehicle);
        EntryTicket entryTicket = new EntryTicket(vehicle);
        entryTicketToParkingSlot.put(entryTicket, parkingSlot);
        return entryTicket;
    }

    private ParkingSlot park(Vehicle vehicle) {
        for (ParkingLevel level : parkingLevels) {
            Optional<ParkingSlot> parkingSlot = level.findAndPark(vehicle);
            if (parkingSlot.isPresent()) return parkingSlot.get();
        }
        throw new ParkingLotFullException(String.format("No empty slot available for vehicle, vehicleType=%s", vehicle.getVehicleType()));
    }

    public ParkingReceipt unparkVehicle(EntryTicket entryTicket) {
        Objects.requireNonNull(entryTicket);
        ParkingSlot parkingSlot = entryTicketToParkingSlot.remove(entryTicket);
        if (parkingSlot == null) {
            throw new InvalidEntryTicketException("No parking slot found for given entry ticket");
        }
        parkingSlot.unpark();
        return createReceipt(entryTicket);
    }

    private ParkingReceipt createReceipt(EntryTicket entryTicket) {
        double totalAmount = pricingStrategy.calculateFare(entryTicket);
        return new ParkingReceipt(entryTicket, totalAmount);
    }

    public double getOccupancyRate() {
        long totalSlots = getTotalSlots();
        long occupiedSlots = getOccupiedSlots();

        return (double) occupiedSlots / totalSlots;
    }

    private long getOccupiedSlots() {
        return parkingLevels
                .stream()
                .flatMap(level ->
                        level.getParkingSlots().stream().filter(ParkingSlot::isOccupied))
                .count();
    }

    private long getTotalSlots() {
        return parkingLevels
                .stream()
                .mapToLong(level ->
                        level.getParkingSlots().size())
                .sum();
    }
}
