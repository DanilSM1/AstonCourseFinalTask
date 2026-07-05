package ru.aston.sorting.validation;

public interface Validator<T> {
    void validate(T value);
}