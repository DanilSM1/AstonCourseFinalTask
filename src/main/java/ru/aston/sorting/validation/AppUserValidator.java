package ru.aston.sorting.validation;

import ru.aston.sorting.model.AppUser;
import ru.aston.sorting.util.Constants;

public class AppUserValidator implements Validator<AppUser> {

    @Override
    public void validate(AppUser user) {
        if (user == null) {
            throw new ValidationException("User must not be null");
        }

        if (user.name() == null || user.name().isBlank()) {
            throw new ValidationException("User name must not be blank");
        }

        if (user.password() == null || user.password().length() < Constants.MIN_PASSWORD_LENGTH) {
            throw new ValidationException("Password length must be at least 8 characters");
        }

        if (user.email() == null || user.email().isBlank()) {
            throw new ValidationException("Email must not be blank");
        }

        if (!user.email().contains(Constants.EMAIL_AT_SYMBOL)
                || !user.email().contains(Constants.EMAIL_DOT_SYMBOL)) {
            throw new ValidationException("Email has invalid format");
        }
    }
}
