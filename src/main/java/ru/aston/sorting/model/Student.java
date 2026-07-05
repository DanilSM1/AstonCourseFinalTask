package ru.aston.sorting.model;

public record Student(String groupNumber, double averageGrade, String recordBookNumber) {

    public static StudentBuilder builder() {
        return new StudentBuilder();
    }
}
