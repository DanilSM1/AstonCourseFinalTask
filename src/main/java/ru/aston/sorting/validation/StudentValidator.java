package ru.aston.sorting.validation;

import ru.aston.sorting.model.Student;
import ru.aston.sorting.util.Constants;

public class StudentValidator implements Validator<Student> {

    @Override
    public void validate(Student student) {
        if (student == null) {
            throw new ValidationException("Student must not be null");
        }

        if (student.groupNumber() == null || student.groupNumber().isBlank()) {
            throw new ValidationException("Group number must not be blank");
        }

        if (student.averageGrade() < Constants.MIN_AVERAGE_GRADE
                || student.averageGrade() > Constants.MAX_AVERAGE_GRADE) {
            throw new ValidationException("Average grade must be between 0 and 5");
        }

        if (student.recordBookNumber() == null || student.recordBookNumber().isBlank()) {
            throw new ValidationException("Record book number must not be blank");
        }
    }
}