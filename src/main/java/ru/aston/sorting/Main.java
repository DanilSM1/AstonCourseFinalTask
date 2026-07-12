package ru.aston.sorting;

import ru.aston.sorting.collection.CustomArrayList;
import ru.aston.sorting.model.Car;
import ru.aston.sorting.output.FileOutputService;

public class Main {

    public static void main(String[] args) {
        CustomArrayList cars = new CustomArrayList();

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

        Car thirdCar = Car.builder()
                .power(120)
                .model("Audi")
                .year(2018)
                .build();

        cars.add(firstCar);
        cars.add(secondCar);
        cars.add(thirdCar);

        FileOutputService fileOutputService = new FileOutputService();

        fileOutputService.appendCollection(
                "Current cars collection",
                cars
        );

        fileOutputService.appendFoundValue(
                "Found car",
                secondCar
        );

        System.out.println("Data was successfully written to file.");
    }
}
