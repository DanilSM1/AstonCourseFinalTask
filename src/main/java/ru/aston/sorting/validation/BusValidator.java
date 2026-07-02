package ru.aston.sorting.validation;

import ru.aston.sorting.model.Bus;
import ru.aston.sorting.util.Constants;

public class BusValidator implements Validator<Bus> {

    @Override
    public void validate(Bus bus) {
        if (bus == null) {
            throw new ValidationException("Bus must not be null");
        }

        if (bus.number() == null || bus.number().isBlank()) {
            throw new ValidationException("Bus number must not be blank");
        }

        if (bus.model() == null || bus.model().isBlank()) {
            throw new ValidationException("Bus model must not be blank");
        }

        if (bus.mileage() < Constants.MIN_MILEAGE) {
            throw new ValidationException("Bus mileage must not be negative");
        }
    }
}