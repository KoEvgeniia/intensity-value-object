package ru.liga.bookingapp.service;

import ru.liga.bookingapp.model.dto.BookingDto;
import ru.liga.bookingapp.model.entity.BookingPeriod;
import ru.liga.bookingapp.model.entity.HotelBooking;
import ru.liga.bookingapp.model.entity.Visitor;
import ru.liga.bookingapp.model.enums.Gender;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class HotelBookingService {

    public BookingDto createBookingDto(
            HotelBooking booking
    ) {
        BookingDto dto = new BookingDto();
        Visitor visitor = booking.getVisitor();
        BookingPeriod bookingPeriod = booking.getBookingPeriod();
        // 1. Полное имя
        dto.setFullName(visitor.fullName());

        // 2. Кол-во ночей
        dto.setNumberOfNights(bookingPeriod.nights());

        // 3. Сколько дней до заезда
        dto.setDaysUntilCheckIn(bookingPeriod.daysUntilCheckIn());

        // 4. Перевод в целевую валюту
        dto.setTotalPriceInBaseCurrency(booking.finalCostBaseRounded() + " USD");
        dto.setTotalPriceInTargetCurrency(booking.finalCostTargetRounded() + " " + booking.getTargetCurrency());

        return dto;
    }
}