package ru.liga.bookingapp.model.entity;

import ru.liga.bookingapp.model.enums.Currency;
import ru.liga.bookingapp.model.enums.Gender;
import ru.liga.bookingapp.model.enums.TaxRate;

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