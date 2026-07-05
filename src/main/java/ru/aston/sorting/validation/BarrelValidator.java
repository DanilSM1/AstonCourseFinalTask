package ru.aston.sorting.validation;

import ru.aston.sorting.model.Barrel;
import ru.aston.sorting.util.Constants;

public class BarrelValidator implements Validator<Barrel> {

    @Override
    public void validate(Barrel barrel) {
        if (barrel == null) {
            throw new ValidationException("Barrel must not be null");
        }

        if (barrel.volume() <= Constants.MIN_VOLUME) {
            throw new ValidationException("Barrel volume must be greater than zero");
        }

        if (barrel.storedMaterial() == null || barrel.storedMaterial().isBlank()) {
            throw new ValidationException("Stored material must not be blank");
        }

        if (barrel.material() == null || barrel.material().isBlank()) {
            throw new ValidationException("Barrel material must not be blank");
        }
    }
}
