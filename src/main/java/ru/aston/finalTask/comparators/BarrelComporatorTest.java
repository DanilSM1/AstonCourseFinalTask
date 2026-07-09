package ru.aston.finalTask.comparators;

import org.junit.jupiter.api.Test;
import ru.aston.sorting.model.Barrel;

import static org.junit.jupiter.api.Assertions.*;

class BarrelComparatorTest {

    private final BarrelComparator comparator = new BarrelComparator();

    @Test
    void shouldCompareBarrels() {
        Barrel barrel1 = Barrel.builder()
                .volume(100.0)
                .storedMaterial("Water")
                .material("Steel")
                .build();

        Barrel barrel2 = Barrel.builder()
                .volume(200.0)
                .storedMaterial("Oil")
                .material("Plastic")
                .build();

        assertTrue(comparator.compare(barrel1, barrel2) < 0);
    }

    @Test
    void shouldReturnZeroForEqualBarrels() {
        Barrel barrel1 = Barrel.builder()
                .volume(100.0)
                .storedMaterial("Water")
                .material("Steel")
                .build();

        Barrel barrel2 = Barrel.builder()
                .volume(100.0)
                .storedMaterial("Water")
                .material("Steel")
                .build();

        assertEquals(0, comparator.compare(barrel1, barrel2));
    }
}