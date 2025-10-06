package ru.liga.bookingapp.model.entity;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class BookingPeriod {
    private final LocalDate checkInDate;
    private final LocalDate checkOutDate;

    public BookingPeriod(LocalDate checkInDate, LocalDate checkOutDate) {
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
    }

    public Long nights() {
        return ChronoUnit.DAYS.between(checkInDate, checkOutDate);
    }

    public Long daysUntilCheckIn() {
        long daysUntilCheckIn = ChronoUnit.DAYS.between(LocalDate.now(), checkInDate);
        if (daysUntilCheckIn < 0) {
            daysUntilCheckIn = 0;
        }
        return daysUntilCheckIn;
    }
}
