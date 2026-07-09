package ru.aston.finalTask.comparators;

import org.junit.jupiter.api.Test;
import ru.aston.sorting.model.Car;

import static org.junit.jupiter.api.Assertions.assertTrue;

class CarComparatorTest {

    private final CarComparator comparator = new CarComparator();

    @Test
    void shouldCompareByPower() {

        Car car1 = Car.builder()
                .power(100)
                .model("BMW")
                .year(2020)
                .build();

        Car car2 = Car.builder()
                .power(200)
                .model("Audi")
                .year(2018)
                .build();

        assertTrue(comparator.compare(car1, car2) < 0);
    }
}

