package ru.aston.sorting.model;

public class BusBuilder {
    private String number;
    private String model;
    private int mileage;

    public BusBuilder number(String number) {
        this.number = number;
        return this;
    }

    public BusBuilder model(String model) {
        this.model = model;
        return this;
    }

    public BusBuilder mileage(int mileage) {
        this.mileage = mileage;
        return this;
    }

    public Bus build() {
        return new Bus(number, model, mileage);
    }
}
