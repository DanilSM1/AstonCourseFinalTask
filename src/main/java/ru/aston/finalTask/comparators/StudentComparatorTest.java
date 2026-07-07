package ru.aston.finalTask.comparators;

import org.junit.jupiter.api.Test;
import ru.aston.sorting.model.Student;

import static org.junit.jupiter.api.Assertions.*;

class StudentComparatorTest {

    private final StudentComparator comparator = new StudentComparator();

    @Test
    void shouldCompareStudentsCorrectly() {

        Student student1 = Student.builder()
                .groupNumber("A101")
                .averageGrade(4.5)
                .recordBookNumber("1001")
                .build();

        Student student2 = Student.builder()
                .groupNumber("B101")
                .averageGrade(5.0)
                .recordBookNumber("1002")
                .build();

        assertTrue(comparator.compare(student1, student2) < 0);
    }

    @Test
    void shouldReturnZeroForEqualStudents() {

        Student student1 = Student.builder()
                .groupNumber("A101")
                .averageGrade(4.5)
                .recordBookNumber("1001")
                .build();

        Student student2 = Student.builder()
                .groupNumber("A101")
                .averageGrade(4.5)
                .recordBookNumber("1001")
                .build();

        assertEquals(0, comparator.compare(student1, student2));
    }
}
