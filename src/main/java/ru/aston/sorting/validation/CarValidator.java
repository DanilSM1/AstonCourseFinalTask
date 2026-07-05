package ru.aston.sorting.validation;

import ru.aston.sorting.model.Car;
import ru.aston.sorting.util.Constants;

public class CarValidator implements Validator<Car> {

    @Override
    public void validate(Car car) {
        if (car == null) {
            throw new ValidationException("Car must not be null");
        }

        if (car.power() < Constants.MIN_POWER) {
            throw new ValidationException("Car power must be greater than zero");
        }

        if (car.model() == null || car.model().isBlank()) {
            throw new ValidationException("Car model must not be blank");
        }

        if (car.year() < Constants.MIN_PRODUCTION_YEAR
                || car.year() > Constants.MAX_PRODUCTION_YEAR) {
            throw new ValidationException("Invalid car production year");
        }
    }
}
