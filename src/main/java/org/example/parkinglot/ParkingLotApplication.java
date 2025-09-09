package org.example.parkinglot;

import org.example.parkinglot.dto.*;
import org.example.parkinglot.dto.pricingstrategy.BaseRatePricingStrategy;
import org.example.parkinglot.dto.pricingstrategy.DynamicPricingStrategy;
import org.example.parkinglot.dto.pricingstrategy.ratemultiplier.OccupancySurgeMultiplier;
import org.example.parkinglot.dto.pricingstrategy.ratemultiplier.TimeOfDaySurgeMultiplier;
import org.example.parkinglot.dto.pricingstrategy.ratemultiplier.WeekendSurchargeRateMultiplier;
import org.example.parkinglot.enums.ParkingSlotType;
import org.example.parkinglot.enums.VehicleType;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CountDownLatch;

public class ParkingLotApplication {
    public static void main(String[] args) throws InterruptedException {
        // Step 1: Create parking levels with slots of different types
        List<ParkingLevel> parkingLevels = new ArrayList<>();

        List<ParkingSlot> parkingSlots = new ArrayList<>();
        parkingSlots.add(new ParkingSlot(1, ParkingSlotType.SMALL));
        parkingSlots.add(new ParkingSlot(2, ParkingSlotType.SMALL));
        parkingSlots.add(new ParkingSlot(3, ParkingSlotType.MEDIUM));
        parkingSlots.add(new ParkingSlot(4, ParkingSlotType.MEDIUM));
        parkingSlots.add(new ParkingSlot(5, ParkingSlotType.LARGE));
        ParkingLevel level1 = new ParkingLevel(1, parkingSlots);


        parkingSlots = new ArrayList<>();
        parkingSlots.add(new ParkingSlot(6, ParkingSlotType.SMALL));
        parkingSlots.add(new ParkingSlot(7, ParkingSlotType.MEDIUM));
        parkingSlots.add(new ParkingSlot(8, ParkingSlotType.LARGE));
        ParkingLevel level2 = new ParkingLevel(2, parkingSlots);


        parkingLevels.add(level1);
        parkingLevels.add(level2);

        // Step 2: Initialize parking lot
        DynamicPricingStrategy dynamicPricingStrategy = new DynamicPricingStrategy(new BaseRatePricingStrategy());
        ParkingLot parkingLot = new ParkingLot(parkingLevels, dynamicPricingStrategy);
        dynamicPricingStrategy.addRateMultiplier(new OccupancySurgeMultiplier(parkingLot));
        dynamicPricingStrategy.addRateMultiplier(new WeekendSurchargeRateMultiplier());
        dynamicPricingStrategy.addRateMultiplier(new TimeOfDaySurgeMultiplier(9, 10));

        // Step 3: Park vehicles
        Vehicle bike = new Vehicle("KA01AB1234", VehicleType.BIKE);   // needs SMALL slot
        Vehicle car = new Vehicle("KA02XY9876", VehicleType.CAR);     // needs MEDIUM slot
        Vehicle truck = new Vehicle("KA03TR4455", VehicleType.TRUCK); // needs LARGE slot

        EntryTicket ticket1 = parkingLot.parkVehicle(bike);
        System.out.println("Bike parked with ticket: " + ticket1);

        EntryTicket ticket2 = parkingLot.parkVehicle(car);
        System.out.println("Car parked with ticket: " + ticket2);

        EntryTicket ticket3 = parkingLot.parkVehicle(truck);
        System.out.println("Truck parked with ticket: " + ticket3);

        // Step 4: Unpark a vehicle
        ParkingReceipt parkingReceipt = parkingLot.unparkVehicle(ticket2);
        System.out.println("Vehicle unparked, receipt: " + parkingReceipt);


        int numThreads = 20;
        CountDownLatch latch = new CountDownLatch(numThreads);

        Runnable task = () -> {
            try {
                // Each thread creates a random vehicle
                Vehicle vehicle = new Vehicle(
                        "KA-" + UUID.randomUUID().toString().substring(0, 5),
                        randomVehicleType()
                );

                // Try parking
                EntryTicket ticket = null;
                try {
                    ticket = parkingLot.parkVehicle(vehicle);
                    System.out.println(Thread.currentThread().getName() + " parked " + vehicle);
                } catch (Exception e) {
                    System.out.println(Thread.currentThread().getName() + " failed to park: " + e.getMessage());
                }

                // Simulate time inside parking lot
                Thread.sleep((long) (Math.random() * 200));

                // Try unparking
                if (ticket != null) {
                    try {
                        ParkingReceipt receipt = parkingLot.unparkVehicle(ticket);
                        System.out.println(Thread.currentThread().getName() + " unparked " +
                                ticket.getVehicle() +
                                " -> " + receipt);
                    } catch (Exception e) {
                        System.out.println(Thread.currentThread().getName() + " failed to unpark: " + e.getMessage());
                    }
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            } finally {
                latch.countDown();
            }
        };

        // Launch threads
        for (int i = 0; i < numThreads; i++) {
            new Thread(task, "Thread-" + i).start();
        }

        latch.await(); // wait until all threads finish
        System.out.println("=== Test completed ===");
    }

    private static VehicleType randomVehicleType() {
        VehicleType[] types = VehicleType.values();
        return types[(int) (Math.random() * types.length)];
    }
}
