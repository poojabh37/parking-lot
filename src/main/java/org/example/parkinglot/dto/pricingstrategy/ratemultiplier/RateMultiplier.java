package org.example.parkinglot.dto.pricingstrategy.ratemultiplier;

import org.example.parkinglot.dto.EntryTicket;

public interface RateMultiplier {

    double getMultiplier(EntryTicket entryTicket);

}
