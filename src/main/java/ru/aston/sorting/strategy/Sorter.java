package ru.aston.sorting.strategy;

import java.util.Comparator;

public class Sorter<T> {
    private SortStrategy<T> sortStrategy;

    public void setSortStrategy(SortStrategy<T> sortStrategy) {
        this.sortStrategy = sortStrategy;
    }

    public void sort(T[] array, Comparator<? super T> comparator) {
        if (sortStrategy == null) {
            throw new IllegalStateException("Стратегия не выбрана");
        }

        sortStrategy.sort(array, comparator);
    }
}
