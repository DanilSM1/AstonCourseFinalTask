package ru.aston.sorting.model;

public record Barrel(double volume, String storedMaterial, String material) {

    public static BarrelBuilder builder() {
        return new BarrelBuilder();
    }
}