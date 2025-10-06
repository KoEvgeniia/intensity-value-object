package ru.liga.bookingapp.model.entity;

import lombok.Getter;
import ru.liga.bookingapp.model.enums.Currency;
import ru.liga.bookingapp.model.enums.TaxRate;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class HotelBooking {
    public static final double INSURANCE_RATE_UNDER_65 = 2.0;
    public static final double INSURANCE_RATE_65_PLUS = 3.0;
    public static final double USD_TO_EUR_RATE = 0.9;
    @Getter
    final private Visitor visitor;
    @Getter
    final private BookingPeriod bookingPeriod;
    final private double baseNightPrice;
    final private TaxRate taxRate;
    @Getter
    final private Currency targetCurrency;

    public HotelBooking(Visitor visitor, BookingPeriod bookingPeriod, double baseNightPrice, TaxRate taxRate, Currency targetCurrency) {
        this.visitor = visitor;
        this.bookingPeriod = bookingPeriod;
        this.baseNightPrice = baseNightPrice;
        this.taxRate = taxRate;
        this.targetCurrency = targetCurrency;
    }

    public BigDecimal finalCostBaseRounded() {
        return BigDecimal.valueOf(this.finalCostBase())
                .setScale(2, RoundingMode.HALF_UP);
    }

    public BigDecimal finalCostTargetRounded() {
        double finalCostInTarget = this.finalCostBase() * USD_TO_EUR_RATE;
        return BigDecimal.valueOf(finalCostInTarget)
                .setScale(2, RoundingMode.HALF_UP);
    }

    private double costWithTax() {
        double baseCostWithoutTax = baseNightPrice * bookingPeriod.nights();
        return baseCostWithoutTax * (1.0 + taxRate.getRate());
    }

    private double insuranceCost() {
        double insuranceRate = (visitor.age() < 65) ? INSURANCE_RATE_UNDER_65 : INSURANCE_RATE_65_PLUS;
        return insuranceRate * bookingPeriod.nights();
    }

    private double finalCostBase() {
        return this.costWithTax() + this.insuranceCost();
    }
}