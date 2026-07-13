package ru.aston.sorting.strategy;

import java.util.Arrays;
import java.util.Comparator;
import java.util.function.Function;

public class EvenSortAdapter<T> implements SortStrategy<T> {
    private final SortStrategy<T> sortStrategy;
    private final Function<T, Integer> numericValueExtractor;

    public EvenSortAdapter(SortStrategy<T> sortStrategy, Function<T, Integer> numericValueExtractor) {
        this.sortStrategy = sortStrategy;
        this.numericValueExtractor = numericValueExtractor;
    }

    @Override
    public void sort(T[] array, Comparator<? super T> comparator) {
        if (array == null || array.length < 2) {
            return;
        }

        T[] evenElements = (T[]) new Object[array.length];
        int evenCount = 0;

        for (T item : array) {
            if (numericValueExtractor.apply(item) % 2 == 0) {
                evenElements[evenCount] = item;
                evenCount++;
            }
        }

        if (evenCount > 1) {
            T[] realEvenArray = Arrays.copyOf(evenElements, evenCount);

            sortStrategy.sort(realEvenArray, comparator);

            int index = 0;
            for (int i = 0; i < array.length; i++) {
                if (numericValueExtractor.apply(array[i]) % 2 == 0) {
                    array[i] = realEvenArray[index];
                    index++;
                }
            }
        }
    }
}
