package ru.aston.finalTask.comparators;

import ru.aston.sorting.model.Car;

import java.util.Comparator;

public class CarComparator implements Comparator<Car> {

    @Override
    public int compare(Car car1, Car car2) {
        return Comparator
                .comparing(Car::power)
                .thenComparing(Car::model)
                .thenComparing(Car::year)
                .compare(car1, car2);
    }
}