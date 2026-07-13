package ru.aston.sorting.strategy;

import org.junit.jupiter.api.Test;
import ru.aston.sorting.model.Car;

import java.util.Comparator;

import static org.junit.jupiter.api.Assertions.*;

class SorterTest {

    @Test
    void shouldSortUsingSetStrategy() {
        Sorter<Car> sorter = new Sorter<>();
        sorter.setSortStrategy(new BubbleSort<>());

        Car[] cars = {
                Car.builder().power(150).model("Toyota").year(2020).build(),
                Car.builder().power(120).model("Audi").year(2018).build(),
                Car.builder().power(180).model("BMW").year(2022).build()
        };

        sorter.sort(cars, Comparator.comparingInt(Car::power));

        assertEquals(120, cars[0].power());
        assertEquals(150, cars[1].power());
        assertEquals(180, cars[2].power());
    }

    @Test
    void shouldThrowExceptionWhenStrategyNotSet() {
        Sorter<Car> sorter = new Sorter<>();
        Car[] cars = {};

        assertThrows(IllegalStateException.class,
                () -> sorter.sort(cars, Comparator.comparingInt(Car::power)));
    }

    @Test
    void shouldWorkWithAllStrategies() {
        SortStrategy<Car>[] strategies = new SortStrategy[]{
                new BubbleSort<>(),
                new InsertionSort<>(),
                new SelectionSort<>(),
                new MergeSort<>()
        };

        Car[] original = {
                Car.builder().power(150).model("Toyota").year(2020).build(),
                Car.builder().power(120).model("Audi").year(2018).build(),
                Car.builder().power(180).model("BMW").year(2022).build()
        };

        for (SortStrategy<Car> strategy : strategies) {
            Sorter<Car> sorter = new Sorter<>();
            sorter.setSortStrategy(strategy);

            Car[] cars = {
                    Car.builder().power(150).model("Toyota").year(2020).build(),
                    Car.builder().power(120).model("Audi").year(2018).build(),
                    Car.builder().power(180).model("BMW").year(2022).build()
            };

            sorter.sort(cars, Comparator.comparingInt(Car::power));

            assertEquals(120, cars[0].power());
            assertEquals(150, cars[1].power());
            assertEquals(180, cars[2].power());
        }
    }
}