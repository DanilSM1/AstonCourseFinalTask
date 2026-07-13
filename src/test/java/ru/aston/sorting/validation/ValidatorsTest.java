package ru.aston.sorting.validation;

import org.junit.jupiter.api.Test;
import ru.aston.sorting.model.*;

import static org.junit.jupiter.api.Assertions.*;

class ValidatorsTest {

    @Test
    void shouldValidateAppUser() {
        AppUserValidator validator = new AppUserValidator();

        AppUser validUser = AppUser.builder()
                .name("John Doe")
                .password("password123")
                .email("john@example.com")
                .build();

        assertDoesNotThrow(() -> validator.validate(validUser));

        AppUser invalidUser = AppUser.builder()
                .name("")
                .password("123")
                .email("invalid")
                .build();

        assertThrows(ValidationException.class, () -> validator.validate(invalidUser));
    }

    @Test
    void shouldValidateBarrel() {
        BarrelValidator validator = new BarrelValidator();

        Barrel validBarrel = Barrel.builder()
                .volume(50.5)
                .storedMaterial("Oil")
                .material("Metal")
                .build();

        assertDoesNotThrow(() -> validator.validate(validBarrel));

        Barrel invalidBarrel = Barrel.builder()
                .volume(-10.0)
                .storedMaterial("")
                .material("")
                .build();

        assertThrows(ValidationException.class, () -> validator.validate(invalidBarrel));
    }

    @Test
    void shouldValidateBus() {
        BusValidator validator = new BusValidator();

        Bus validBus = Bus.builder()
                .number("A123")
                .model("Mercedes")
                .mileage(50000)
                .build();

        assertDoesNotThrow(() -> validator.validate(validBus));

        Bus invalidBus = Bus.builder()
                .number("")
                .model("")
                .mileage(-100)
                .build();

        assertThrows(ValidationException.class, () -> validator.validate(invalidBus));
    }

    @Test
    void shouldValidateCar() {
        CarValidator validator = new CarValidator();

        Car validCar = Car.builder()
                .power(150)
                .model("Toyota")
                .year(2020)
                .build();

        assertDoesNotThrow(() -> validator.validate(validCar));

        Car invalidCar = Car.builder()
                .power(0)
                .model("")
                .year(1800)
                .build();

        assertThrows(ValidationException.class, () -> validator.validate(invalidCar));
    }

    @Test
    void shouldValidateStudent() {
        StudentValidator validator = new StudentValidator();

        Student validStudent = Student.builder()
                .groupNumber("Group-101")
                .averageGrade(4.5)
                .recordBookNumber("RB-12345")
                .build();

        assertDoesNotThrow(() -> validator.validate(validStudent));

        Student invalidStudent = Student.builder()
                .groupNumber("")
                .averageGrade(6.0)
                .recordBookNumber("")
                .build();

        assertThrows(ValidationException.class, () -> validator.validate(invalidStudent));
    }
}