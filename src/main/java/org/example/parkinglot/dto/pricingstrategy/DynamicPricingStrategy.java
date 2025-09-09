package org.example.parkinglot.dto.pricingstrategy;

import org.example.parkinglot.dto.EntryTicket;
import org.example.parkinglot.dto.pricingstrategy.ratemultiplier.RateMultiplier;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class DynamicPricingStrategy implements PricingStrategy {

    private final BaseRatePricingStrategy baseFareStrategy;
    private final List<RateMultiplier> multipliers = new ArrayList<>();

    public DynamicPricingStrategy(BaseRatePricingStrategy baseRatePricingStrategyStrategy) {
        Objects.requireNonNull(baseRatePricingStrategyStrategy);
        this.baseFareStrategy = baseRatePricingStrategyStrategy;
    }

    public void addRateMultiplier(RateMultiplier rateMultiplier) {
        multipliers.add(rateMultiplier);
    }

    @Override
    public double calculateFare(EntryTicket entryTicket) {
        Objects.requireNonNull(entryTicket);
        double baseFare = baseFareStrategy.calculateFare(entryTicket);
        double totalFare = baseFare * getMultiplier(entryTicket);
        return Math.round(totalFare * 100.0) / 100.0;
    }

    private double getMultiplier(EntryTicket entryTicket) {
        double multiplier = 1;
        for (RateMultiplier rateMultiplier : multipliers) {
            multiplier *= rateMultiplier.getMultiplier(entryTicket);
        }
        return multiplier;
    }
}
