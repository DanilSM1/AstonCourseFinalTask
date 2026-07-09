package ru.aston.finalTask.comparators;

import ru.aston.sorting.model.Bus;

import java.util.Comparator;

public class BusComparator implements Comparator<Bus> {

    @Override
    public int compare(Bus bus1, Bus bus2) {
        return Comparator
                .comparing(Bus::number)
                .thenComparing(Bus::model)
                .thenComparing(Bus::mileage)
                .compare(bus1, bus2);
    }
}
