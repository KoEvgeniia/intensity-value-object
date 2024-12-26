package ru.liga;

import ru.liga.booking_app.model.dto.BookingDto;
import ru.liga.booking_app.model.entity.HotelBooking;
import ru.liga.booking_app.model.enums.Currency;
import ru.liga.booking_app.model.enums.Gender;
import ru.liga.booking_app.model.enums.TaxRate;
import ru.liga.booking_app.model.service.HotelBookingService;

import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));

        // 1. Создаём бронирование
        HotelBooking booking = new HotelBooking(
                "John",
                "Doe",
                Gender.MALE,
                LocalDate.of(1950, 3, 10),
                LocalDate.of(2025, 7, 1),
                LocalDate.of(2025, 7, 6),
                150.0,            // базовая цена (USD)
                TaxRate.STANDARD, // налог 10%
                Currency.EUR      // хотим увидеть в EUR
        );

        // 2. Инициализируем сервис
        HotelBookingService service = new HotelBookingService();

        // 3. Параметры для страховки и курса
        double insuranceRateUnder65 = 2.0;
        double insuranceRate65Plus = 3.0;
        double usdToEur = 0.9;             // курс перевода USD->EUR

        // 4. Получаем результат
        BookingDto dto = service.createBookingDto(
                booking,
                insuranceRateUnder65,
                insuranceRate65Plus,
                usdToEur
        );

        // 5. Выводим красивое сообщение
        System.out.println(
                "==============================================\n" +
                        "         РЕЗУЛЬТАТ ОФОРМЛЕНИЯ БРОНИРОВАНИЯ     \n" +
                        "==============================================\n" +
                        "  Имя гостя: " + dto.getFullName() + "\n" +
                        "  Количество ночей: " + dto.getNumberOfNights() + "\n" +
                        "  Осталось дней до заезда: " + dto.getDaysUntilCheckIn() + "\n" +
                        "  Цена в базовой валюте (USD): " + dto.getTotalPriceInBaseCurrency() + "\n" +
                        "  Цена в целевой валюте (" + booking.targetCurrency() + "): " + dto.getTotalPriceInTargetCurrency() + "\n" +
                        "=============================================="
        );
    }
}