package ru.liga.booking_app.model.service;

import ru.liga.booking_app.model.dto.BookingDto;
import ru.liga.booking_app.model.entity.HotelBooking;
import ru.liga.booking_app.model.enums.Gender;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class HotelBookingService {

    private static final long MIN_DAYS_UNTIL_CHECKIN = 0;

    public BookingDto createBookingDto (
            HotelBooking booking,
            Double insuranceRateUnder65,
            Double insuranceRate65Plus,
            Double exchangeRate
    ) {
        BookingDto dto = new BookingDto();

        // 1. Полное имя
        String title = (booking.gender() == Gender.MALE) ? "Mr." : "Mrs.";
        String fullName = title + " " + booking.firstName() + " " + booking.lastName();
        dto.setFullName(fullName);

        // 2. Кол-во ночей
        Long nights = ChronoUnit.DAYS.between(booking.checkInDate(), booking.checkOutDate());
        dto.setNumberOfNights(nights);

        // 3. Сколько дней до заезда
        long daysUntilCheckIn = ChronoUnit.DAYS.between(LocalDate.now(), booking.checkInDate());
        daysUntilCheckIn = validateDaysUntilCheckIn(daysUntilCheckIn);
        dto.setDaysUntilCheckIn(daysUntilCheckIn);

        // 4. Возраст гостя
        long age = ChronoUnit.YEARS.between(booking.dateOfBirth(), LocalDate.now());

        // 5. Базовая стоимость (допустим, она в USD)
        double baseCostWithoutTax = booking.baseNightPrice() * nights;

        // 6. Налог
        double costWithTax = baseCostWithoutTax * (1.0 + booking.taxRate().getRate());

        // 7. Страховка
        double insuranceRate = (age < 65) ? insuranceRateUnder65 : insuranceRate65Plus;
        double insuranceCost = insuranceRate * nights;

        double finalCostBase = costWithTax + insuranceCost;
        BigDecimal finalCostBaseRounded = BigDecimal.valueOf(finalCostBase)
                .setScale(2, RoundingMode.HALF_UP);

        // 8. Перевод в целевую валюту
        double finalCostInTarget = finalCostBase * exchangeRate;
        BigDecimal finalCostTargetRounded = BigDecimal.valueOf(finalCostInTarget)
                .setScale(2, RoundingMode.HALF_UP);

        dto.setTotalPriceInBaseCurrency(finalCostBaseRounded + " USD");
        dto.setTotalPriceInTargetCurrency(finalCostTargetRounded + " " + booking.targetCurrency());

        return dto;
    }

    private long validateDaysUntilCheckIn(long daysUntilCheckIn) {
        if (daysUntilCheckIn < MIN_DAYS_UNTIL_CHECKIN) {
            daysUntilCheckIn = MIN_DAYS_UNTIL_CHECKIN;
        }

        return daysUntilCheckIn;
    }
}