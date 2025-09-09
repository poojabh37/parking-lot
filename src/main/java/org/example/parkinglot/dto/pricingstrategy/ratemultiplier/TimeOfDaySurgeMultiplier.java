package org.example.parkinglot.dto.pricingstrategy.ratemultiplier;

import org.example.parkinglot.dto.EntryTicket;

import java.util.Objects;

public class TimeOfDaySurgeMultiplier implements RateMultiplier {

    private final int peakHourStart;
    private final int peakHourEnd;
    private static final double SURGE_MULTIPLIER = 1.2;

    public TimeOfDaySurgeMultiplier(int peakHourStart, int peakHourEnd) {
        if (peakHourStart < 0 || peakHourStart > 23 || peakHourEnd < 0 || peakHourEnd > 23) {
            throw new IllegalArgumentException("Peak hours must be between 0 and 23");
        }
        this.peakHourStart = peakHourStart;
        this.peakHourEnd = peakHourEnd;
    }

    @Override
    public double getMultiplier(EntryTicket entryTicket) {
        Objects.requireNonNull(entryTicket);
        int hour = entryTicket.getEntryTime().getHour();
        if (hour >= peakHourStart && hour < peakHourEnd) {
            return SURGE_MULTIPLIER;
        }
        return 1;
    }
}
