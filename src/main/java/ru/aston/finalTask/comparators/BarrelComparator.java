package ru.aston.finalTask.comparators;

import ru.aston.sorting.model.Barrel;

import java.util.Comparator;

public class BarrelComparator implements Comparator<Barrel> {

    @Override
    public int compare(Barrel barrel1, Barrel barrel2) {
        return Comparator
                .comparing(Barrel::volume)
                .thenComparing(Barrel::storedMaterial)
                .thenComparing(Barrel::material)
                .compare(barrel1, barrel2);
    }
}
