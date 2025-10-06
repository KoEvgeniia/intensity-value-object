package ru.liga.bookingapp.model.entity;

import ru.liga.bookingapp.model.enums.Gender;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Visitor {
    private final String firstName;
    private final String lastName;
    private final Gender gender;
    private final LocalDate dateOfBirth;

    public Visitor(String firstName, String lastName, Gender gender, LocalDate dateOfBirth) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.gender = gender;
        this.dateOfBirth = dateOfBirth;
    }

    public String fullName() {
        String title = (gender == Gender.MALE) ? "Mr." : "Mrs.";
        return title + " " + firstName + " " + lastName;
    }

    public long age() {
        return ChronoUnit.YEARS.between(dateOfBirth, LocalDate.now());
    }
}
