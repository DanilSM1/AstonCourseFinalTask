package ru.aston.finalTask.comparators;

import org.junit.jupiter.api.Test;
import ru.aston.sorting.model.Bus;

import static org.junit.jupiter.api.Assertions.*;

class BusComparatorTest {

    private final BusComparator comparator = new BusComparator();

    @Test
    void shouldCompareBuses() {
        Bus bus1 = Bus.builder()
                .number("A101")
                .model("Mercedes")
                .mileage(100000)
                .build();

        Bus bus2 = Bus.builder()
                .number("B101")
                .model("Volvo")
                .mileage(80000)
                .build();

        assertTrue(comparator.compare(bus1, bus2) < 0);
    }

    @Test
    void shouldReturnZeroForEqualBuses() {
        Bus bus1 = Bus.builder()
                .number("A101")
                .model("Mercedes")
                .mileage(100000)
                .build();

        Bus bus2 = Bus.builder()
                .number("A101")
                .model("Mercedes")
                .mileage(100000)
                .build();

        assertEquals(0, comparator.compare(bus1, bus2));
    }
}
