package ru.aston.sorting.model;

public record Bus(String number, String model, int mileage) {

    public static BusBuilder builder() {
        return new BusBuilder();
    }
}
