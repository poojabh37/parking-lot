package org.example.parkinglot.dto;

import lombok.Data;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

@Data
public class EntryTicket {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd-MMM-yyyy hh:mm a");

    private final String entryTicketId;
    private final Vehicle vehicle;
    private final LocalDateTime entryTime;

    public EntryTicket(Vehicle vehicle) {
        this.entryTicketId = UUID.randomUUID().toString();
        this.vehicle = vehicle;
        this.entryTime = LocalDateTime.now();
    }

    @Override
    public String toString() {
        return "EntryTicket{" +
                "entryTicketId='" + entryTicketId + '\'' +
                ", vehicle=" + vehicle +
                ", entryTime=" + entryTime.format(FORMATTER) +
                '}';
    }
}
