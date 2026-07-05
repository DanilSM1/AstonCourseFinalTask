package ru.aston.sorting.model;

public record AppUser(String name, String password, String email) {

    public static AppUserBuilder builder() {
        return new AppUserBuilder();
    }
}
