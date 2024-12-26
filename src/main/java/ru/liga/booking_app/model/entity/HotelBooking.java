package ru.liga.booking_app.model.entity;

import ru.liga.booking_app.model.enums.Currency;
import ru.liga.booking_app.model.enums.Gender;
import ru.liga.booking_app.model.enums.TaxRate;

import java.time.LocalDate;


public record HotelBooking(String firstName,
                           String lastName,
                           Gender gender,
                           LocalDate dateOfBirth,
                           LocalDate checkInDate,
                           LocalDate checkOutDate,
                           Double baseNightPrice,
                           TaxRate taxRate,
                           Currency targetCurrency
) {
}