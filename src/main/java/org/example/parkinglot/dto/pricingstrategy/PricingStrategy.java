package org.example.parkinglot.dto.pricingstrategy;

import org.example.parkinglot.dto.EntryTicket;

public interface PricingStrategy {

    double calculateFare(EntryTicket entryTicket);

}
