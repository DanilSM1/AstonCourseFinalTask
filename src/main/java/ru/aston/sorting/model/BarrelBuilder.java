package ru.aston.sorting.model;

public class BarrelBuilder {
    private double volume;
    private String storedMaterial;
    private String material;

    public BarrelBuilder volume(double volume) {
        this.volume = volume;
        return this;
    }

    public BarrelBuilder storedMaterial(String storedMaterial) {
        this.storedMaterial = storedMaterial;
        return this;
    }

    public BarrelBuilder material(String material) {
        this.material = material;
        return this;
    }

    public Barrel build() {
        return new Barrel(volume, storedMaterial, material);
    }
}
