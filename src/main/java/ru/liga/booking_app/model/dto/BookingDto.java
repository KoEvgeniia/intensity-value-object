package ru.liga.booking_app.model.dto;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class BookingDto {

    private String fullName;
    private long numberOfNights;
    private long daysUntilCheckIn;
    private String totalPriceInBaseCurrency;
    private String totalPriceInTargetCurrency;
}