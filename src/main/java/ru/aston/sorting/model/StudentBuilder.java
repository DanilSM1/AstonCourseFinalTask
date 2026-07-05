package ru.aston.sorting.model;

public class StudentBuilder {
    private String groupNumber;
    private double averageGrade;
    private String recordBookNumber;

    public StudentBuilder groupNumber(String groupNumber) {
        this.groupNumber = groupNumber;
        return this;
    }

    public StudentBuilder averageGrade(double averageGrade) {
        this.averageGrade = averageGrade;
        return this;
    }

    public StudentBuilder recordBookNumber(String recordBookNumber) {
        this.recordBookNumber = recordBookNumber;
        return this;
    }

    public Student build() {
        return new Student(groupNumber, averageGrade, recordBookNumber);
    }
}
