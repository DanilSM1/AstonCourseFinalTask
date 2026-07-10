package ru.aston.sorting.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CarBuilderTest {

    @Test
    void whenBuildCar_thenReturnCarWithCorrectFields() {
        Car car = Car.builder()
                .power(150)
                .model("Toyota")
                .year(2020)
                .build();

        assertEquals(150, car.power());
        assertEquals("Toyota", car.model());
        assertEquals(2020, car.year());
    }
}
