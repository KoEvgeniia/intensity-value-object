package ru.liga.booking_app.model.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum TaxRate {

    ZERO(0.0),
    STANDARD(0.1),
    LUXURY(0.2);

    private final double rate;
}