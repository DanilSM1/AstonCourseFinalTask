package ru.aston.sorting.output;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import ru.aston.sorting.collection.CustomArrayList;
import ru.aston.sorting.model.Car;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertTrue;

class FileOutputServiceTest {

    @TempDir
    Path tempDir;

    @Test
    void whenAppendCollection_thenCreateFileAndWriteCollection() throws IOException {
        Path outputFile = tempDir.resolve("result.txt");
        FileOutputService fileOutputService = new FileOutputService();

        CustomArrayList<Car> cars = new CustomArrayList<>();
        cars.add(Car.builder()
                .power(150)
                .model("Toyota")
                .year(2020)
                .build());
        cars.add(Car.builder()
                .power(180)
                .model("BMW")
                .year(2022)
                .build());

        fileOutputService.appendCollection(
                outputFile.toString(),
                "Sorted cars",
                cars
        );

        String fileContent = Files.readString(outputFile);

        assertTrue(Files.exists(outputFile));
        assertTrue(fileContent.contains("Sorted cars"));
        assertTrue(fileContent.contains("Toyota"));
        assertTrue(fileContent.contains("BMW"));
    }

    @Test
    void whenAppendFoundValue_thenCreateFileAndWriteValue() throws IOException {
        Path outputFile = tempDir.resolve("result.txt");
        FileOutputService fileOutputService = new FileOutputService();

        Car car = Car.builder()
                .power(150)
                .model("Toyota")
                .year(2020)
                .build();

        fileOutputService.appendFoundValue(
                outputFile.toString(),
                "Found car",
                car
        );

        String fileContent = Files.readString(outputFile);

        assertTrue(Files.exists(outputFile));
        assertTrue(fileContent.contains("Found car"));
        assertTrue(fileContent.contains("Toyota"));
        assertTrue(fileContent.contains("150"));
        assertTrue(fileContent.contains("2020"));
    }

    @Test
    void whenAppendDataTwice_thenKeepOldDataAndAddNewData() throws IOException {
        Path outputFile = tempDir.resolve("result.txt");
        FileOutputService fileOutputService = new FileOutputService();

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

        fileOutputService.appendFoundValue(
                outputFile.toString(),
                "First found car",
                firstCar
        );

        fileOutputService.appendFoundValue(
                outputFile.toString(),
                "Second found car",
                secondCar
        );

        String fileContent = Files.readString(outputFile);

        assertTrue(fileContent.contains("First found car"));
        assertTrue(fileContent.contains("Toyota"));
        assertTrue(fileContent.contains("Second found car"));
        assertTrue(fileContent.contains("BMW"));
    }
}
