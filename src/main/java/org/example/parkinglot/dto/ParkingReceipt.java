package org.example.parkinglot.dto;

import lombok.Data;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;
import java.util.UUID;

@Data
public class ParkingReceipt {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd-MMM-yyyy hh:mm a");

    private final String receiptId;
    private final String entryTicketId;
    private final Vehicle vehicle;
    private final LocalDateTime entryTime;
    private final LocalDateTime exitTime;
    private final double totalPrice;

    public ParkingReceipt(EntryTicket entryTicket, double totalPrice) {
        Objects.requireNonNull(entryTicket);
        this.receiptId = UUID.randomUUID().toString();
        this.entryTicketId = entryTicket.getEntryTicketId();
        this.vehicle = entryTicket.getVehicle();
        this.entryTime = entryTicket.getEntryTime();
        this.exitTime = LocalDateTime.now();
        this.totalPrice = totalPrice;
    }

    @Override
    public String toString() {
        return "ParkingReceipt{" +
                "receiptId='" + receiptId + '\'' +
                ", entryTicketId='" + entryTicketId + '\'' +
                ", vehicle=" + vehicle +
                ", entryTime=" + entryTime.format(FORMATTER) +
                ", exitTime=" + exitTime.format(FORMATTER) +
                ", totalPrice=" + totalPrice +
                '}';
    }
}

