package ru.aston.finalTask.comparators;

import ru.aston.sorting.model.Student;

import java.util.Comparator;

public class StudentComparator implements Comparator<Student> {

    @Override
    public int compare(Student student1, Student student2) {
        return Comparator
                .comparing(Student::groupNumber)
                .thenComparing(Student::averageGrade)
                .thenComparing(Student::recordBookNumber)
                .compare(student1, student2);
    }
}