package org.example.parkinglot.dto.pricingstrategy.ratemultiplier;

import org.example.parkinglot.dto.EntryTicket;

import java.time.DayOfWeek;
import java.time.LocalDateTime;
import java.util.Objects;

public class WeekendSurchargeRateMultiplier implements RateMultiplier {

    private static final double WEEKEND_SURCHARGE = 1.2;

    @Override
    public double getMultiplier(EntryTicket entryTicket) {
        Objects.requireNonNull(entryTicket);
        if (!isWeekend(entryTicket.getEntryTime())) {
            return 1;
        }
        return WEEKEND_SURCHARGE;
    }

    private boolean isWeekend(LocalDateTime entryTime) {
        DayOfWeek dayOfWeek = entryTime.getDayOfWeek();
        return dayOfWeek == DayOfWeek.SATURDAY || dayOfWeek == DayOfWeek.SUNDAY;
    }
}
