package ru.aston.sorting.model;

public record Car(int power, String model, int year) {

    public static CarBuilder builder() {
        return new CarBuilder();
    }
}