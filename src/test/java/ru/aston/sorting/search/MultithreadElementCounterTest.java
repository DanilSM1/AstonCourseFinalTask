package ru.aston.sorting.search;

import org.junit.jupiter.api.Test;
import ru.aston.sorting.collection.CustomArrayList;
import ru.aston.sorting.model.Car;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MultithreadElementCounterTest {

    @Test
    void whenCountExistingElement_thenReturnCorrectCount() {
        CustomArrayList<Car> collection = new CustomArrayList<>();

        Car targetCar = Car.builder()
                .power(150)
                .model("Toyota")
                .year(2020)
                .build();

        Car anotherCar = Car.builder()
                .power(180)
                .model("BMW")
                .year(2022)
                .build();

        collection.add(targetCar);
        collection.add(anotherCar);
        collection.add(targetCar);
        collection.add(targetCar);

        MultithreadElementCounter counter = new MultithreadElementCounter();

        int result = counter.countAndPrint(collection, targetCar, 2);

        assertEquals(3, result);
    }

    @Test
    void whenCountMissingElement_thenReturnZero() {
        CustomArrayList<Car> collection = new CustomArrayList<>();

        Car firstCar = Car.builder()
                .power(150)
                .model("Toyota")
                .year(2020)
                .build();

        Car secondCar = Car.builder()
                .power(180)
                .model("BMW")
                .year(2022)
                .build();

        Car targetCar = Car.builder()
                .power(200)
                .model("Audi")
                .year(2021)
                .build();

        collection.add(firstCar);
        collection.add(secondCar);

        MultithreadElementCounter counter = new MultithreadElementCounter();

        int result = counter.countAndPrint(collection, targetCar, 2);

        assertEquals(0, result);
    }

    @Test
    void whenCountElementInEmptyCollection_thenReturnZero() {
        CustomArrayList<Car> collection = new CustomArrayList<>();
        MultithreadElementCounter counter = new MultithreadElementCounter();

        Car targetCar = Car.builder()
                .power(150)
                .model("Toyota")
                .year(2020)
                .build();

        int result = counter.countAndPrint(collection, targetCar, 4);

        assertEquals(0, result);
    }

    @Test
    void whenThreadCountGreaterThanCollectionSize_thenReturnCorrectCount() {
        CustomArrayList<Car> collection = new CustomArrayList<>();

        Car targetCar = Car.builder()
                .power(150)
                .model("Toyota")
                .year(2020)
                .build();

        collection.add(targetCar);
        collection.add(targetCar);

        MultithreadElementCounter counter = new MultithreadElementCounter();

        int result = counter.countAndPrint(collection, targetCar, 10);

        assertEquals(2, result);
    }

    @Test
    void whenCollectionIsNull_thenThrowException() {
        MultithreadElementCounter counter = new MultithreadElementCounter();

        Car targetCar = Car.builder()
                .power(150)
                .model("Toyota")
                .year(2020)
                .build();

        assertThrows(IllegalArgumentException.class, () ->
                counter.countAndPrint(null, targetCar, 2)
        );
    }

    @Test
    void whenThreadCountIsInvalid_thenThrowException() {
        CustomArrayList<Car> collection = new CustomArrayList<>();
        MultithreadElementCounter counter = new MultithreadElementCounter();

        Car targetCar = Car.builder()
                .power(150)
                .model("Toyota")
                .year(2020)
                .build();

        collection.add(targetCar);

        assertThrows(IllegalArgumentException.class, () ->
                counter.countAndPrint(collection, targetCar, 0)
        );
    }

    @Test
    void whenCountElement_thenPrintResultToConsole() {
        CustomArrayList<Car> collection = new CustomArrayList<>();

        Car targetCar = Car.builder()
                .power(150)
                .model("Toyota")
                .year(2020)
                .build();

        collection.add(targetCar);
        collection.add(targetCar);

        MultithreadElementCounter counter = new MultithreadElementCounter();

        PrintStream originalOut = System.out;
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStream));

        try {
            counter.countAndPrint(collection, targetCar, 2);
        } finally {
            System.setOut(originalOut);
        }

        String consoleOutput = outputStream.toString();

        assertTrue(consoleOutput.contains("2"));
    }
}