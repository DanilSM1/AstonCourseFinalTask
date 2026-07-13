package ru.aston.sorting.strategy;

import org.junit.jupiter.api.Test;
import ru.aston.sorting.model.Car;

import java.util.Arrays;
import java.util.Comparator;

import static org.junit.jupiter.api.Assertions.*;

class EvenSortAdapterTest {

    @Test
    void shouldSortEvenElementsAndKeepOddInPlace() {
        Car[] cars = {
                Car.builder().power(151).model("Toyota").year(2020).build(),
                Car.builder().power(182).model("BMW").year(2022).build(),
                Car.builder().power(123).model("Audi").year(2018).build(),
                Car.builder().power(204).model("Honda").year(2021).build(),
                Car.builder().power(135).model("Nissan").year(2019).build(),
                Car.builder().power(166).model("Mercedes").year(2023).build()
        };

        Car[] original = Arrays.copyOf(cars, cars.length);
        SortStrategy<Car> mergeSort = new MergeSort<>();
        EvenSortAdapter<Car> adapter = new EvenSortAdapter<>(mergeSort, Car::power);

        adapter.sort(cars, Comparator.comparingInt(Car::power));

        assertEquals(original[0], cars[0]);
        assertEquals(original[2], cars[2]);
        assertEquals(original[4], cars[4]);

        assertEquals(166, cars[1].power());
        assertEquals(182, cars[3].power());
        assertEquals(204, cars[5].power());

        assertTrue(cars[1].power() < cars[3].power());
        assertTrue(cars[3].power() < cars[5].power());
    }

    @Test
    void shouldNotChangeArrayWhenNoEvenElements() {
        Car[] cars = {
                Car.builder().power(151).model("Toyota").year(2020).build(),
                Car.builder().power(123).model("Audi").year(2018).build(),
                Car.builder().power(135).model("Nissan").year(2019).build()
        };

        Car[] original = Arrays.copyOf(cars, cars.length);
        EvenSortAdapter<Car> adapter = new EvenSortAdapter<>(new MergeSort<>(), Car::power);

        adapter.sort(cars, Comparator.comparingInt(Car::power));

        assertArrayEquals(original, cars);
    }

    @Test
    void shouldHandleEmptyArray() {
        Car[] cars = {};
        EvenSortAdapter<Car> adapter = new EvenSortAdapter<>(new MergeSort<>(), Car::power);

        assertDoesNotThrow(() -> adapter.sort(cars, Comparator.comparingInt(Car::power)));
        assertEquals(0, cars.length);
    }

    @Test
    void shouldHandleSingleElement() {
        Car[] cars = {
                Car.builder().power(150).model("Toyota").year(2020).build()
        };

        Car[] original = Arrays.copyOf(cars, cars.length);
        EvenSortAdapter<Car> adapter = new EvenSortAdapter<>(new MergeSort<>(), Car::power);

        adapter.sort(cars, Comparator.comparingInt(Car::power));

        assertArrayEquals(original, cars);
    }

    @Test
    void shouldWorkWithAllEvenElements() {
        Car[] cars = {
                Car.builder().power(150).model("Toyota").year(2020).build(),
                Car.builder().power(180).model("BMW").year(2022).build(),
                Car.builder().power(120).model("Audi").year(2018).build()
        };

        EvenSortAdapter<Car> adapter = new EvenSortAdapter<>(new MergeSort<>(), Car::power);
        adapter.sort(cars, Comparator.comparingInt(Car::power));

        assertEquals(120, cars[0].power());
        assertEquals(150, cars[1].power());
        assertEquals(180, cars[2].power());
    }

    @Test
    void shouldWorkWithBubbleSort() {
        Car[] cars = {
                Car.builder().power(151).model("Toyota").year(2020).build(),
                Car.builder().power(182).model("BMW").year(2022).build(),
                Car.builder().power(123).model("Audi").year(2018).build(),
                Car.builder().power(204).model("Honda").year(2021).build(),
                Car.builder().power(135).model("Nissan").year(2019).build(),
                Car.builder().power(166).model("Mercedes").year(2023).build()
        };

        EvenSortAdapter<Car> adapter = new EvenSortAdapter<>(new BubbleSort<>(), Car::power);
        adapter.sort(cars, Comparator.comparingInt(Car::power));

        assertEquals(151, cars[0].power());
        assertEquals(123, cars[2].power());
        assertEquals(135, cars[4].power());

        assertEquals(166, cars[1].power());
        assertEquals(182, cars[3].power());
        assertEquals(204, cars[5].power());
    }

    @Test
    void shouldWorkWithInsertionSort() {
        Car[] cars = {
                Car.builder().power(151).model("Toyota").year(2020).build(),
                Car.builder().power(182).model("BMW").year(2022).build(),
                Car.builder().power(123).model("Audi").year(2018).build(),
                Car.builder().power(204).model("Honda").year(2021).build(),
                Car.builder().power(135).model("Nissan").year(2019).build(),
                Car.builder().power(166).model("Mercedes").year(2023).build()
        };

        EvenSortAdapter<Car> adapter = new EvenSortAdapter<>(new InsertionSort<>(), Car::power);
        adapter.sort(cars, Comparator.comparingInt(Car::power));

        assertEquals(151, cars[0].power());
        assertEquals(123, cars[2].power());
        assertEquals(135, cars[4].power());

        assertEquals(166, cars[1].power());
        assertEquals(182, cars[3].power());
        assertEquals(204, cars[5].power());
    }

    @Test
    void shouldWorkWithSelectionSort() {
        Car[] cars = {
                Car.builder().power(151).model("Toyota").year(2020).build(),
                Car.builder().power(182).model("BMW").year(2022).build(),
                Car.builder().power(123).model("Audi").year(2018).build(),
                Car.builder().power(204).model("Honda").year(2021).build(),
                Car.builder().power(135).model("Nissan").year(2019).build(),
                Car.builder().power(166).model("Mercedes").year(2023).build()
        };

        EvenSortAdapter<Car> adapter = new EvenSortAdapter<>(new SelectionSort<>(), Car::power);
        adapter.sort(cars, Comparator.comparingInt(Car::power));

        assertEquals(151, cars[0].power());
        assertEquals(123, cars[2].power());
        assertEquals(135, cars[4].power());

        assertEquals(166, cars[1].power());
        assertEquals(182, cars[3].power());
        assertEquals(204, cars[5].power());
    }
}