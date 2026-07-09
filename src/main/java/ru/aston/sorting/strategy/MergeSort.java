package ru.aston.sorting.strategy;

import java.util.Arrays;
import java.util.Comparator;

public class MergeSort<T> implements SortStrategy<T> {
    @Override
    public void sort(T[] array, Comparator<? super T> comparator) {
        mergeSort(array, comparator);
    }

    private void mergeSort(T[] array, Comparator<? super T> comparator) {
        if (array.length < 2) {
            return;
        }

        int mid = array.length / 2;
        T[] left = Arrays.copyOfRange(array, 0, mid);
        T[] right = Arrays.copyOfRange(array, mid, array.length);

        mergeSort(left, comparator);
        mergeSort(right, comparator);

        merge(array, left, right, comparator);
    }

    private void merge(T[] array, T[] left, T[] right, Comparator<? super T> comparator) {
        int leftIndex = 0;
        int rightIndex = 0;
        int arrayIndex = 0;

        while (leftIndex < left.length && rightIndex < right.length) {
            if (comparator.compare(left[leftIndex], right[rightIndex]) <= 0) {
                array[arrayIndex] = left[leftIndex];
                leftIndex++;
            } else {
                array[arrayIndex] = right[rightIndex];
                rightIndex++;
            }
            arrayIndex++;
        }

        while (leftIndex < left.length) {
            array[arrayIndex] = left[leftIndex];
            leftIndex++;
            arrayIndex++;
        }

        while (rightIndex < right.length) {
            array[arrayIndex] = right[rightIndex];
            rightIndex++;
            arrayIndex++;
        }
    }
}
