package ru.aston.sorting.search;

import ru.aston.sorting.collection.CustomArrayList;

public class MultithreadElementCounter {

    private static final int DEFAULT_THREAD_COUNT = 4;

    public <T> int countAndPrint(CustomArrayList<T> collection, T targetElement) {
        return countAndPrint(collection, targetElement, DEFAULT_THREAD_COUNT);
    }

    public <T> int countAndPrint(CustomArrayList<T> collection, T targetElement, int threadCount) {
        validateInput(collection, threadCount);

        if (collection.isEmpty()) {
            System.out.println("Element occurrences count: 0");
            return 0;
        }

        int actualThreadCount = Math.min(threadCount, collection.size());
        int[] partialCounts = new int[actualThreadCount];
        Thread[] threads = new Thread[actualThreadCount];

        int chunkSize = (collection.size() + actualThreadCount - 1) / actualThreadCount;

        for (int threadIndex = 0; threadIndex < actualThreadCount; threadIndex++) {
            int startIndex = threadIndex * chunkSize;
            int endIndex = Math.min(startIndex + chunkSize, collection.size());
            int currentThreadIndex = threadIndex;

            threads[threadIndex] = new Thread(() ->
                    partialCounts[currentThreadIndex] = countInRange(
                            collection,
                            targetElement,
                            startIndex,
                            endIndex
                    )
            );

            threads[threadIndex].start();
        }

        waitForThreads(threads);

        int result = sum(partialCounts);

        System.out.println("Element occurrences count: " + result);

        return result;
    }

    private <T> int countInRange(CustomArrayList<T> collection, T targetElement, int startIndex, int endIndex) {
        int count = 0;

        for (int index = startIndex; index < endIndex; index++) {
            T currentElement = collection.get(index);

            if (areEqual(currentElement, targetElement)) {
                count++;
            }
        }

        return count;
    }

    private <T> boolean areEqual(T currentElement, T targetElement) {
        if (targetElement == null) {
            return currentElement == null;
        }

        return targetElement.equals(currentElement);
    }

    private int sum(int[] partialCounts) {
        int result = 0;

        for (int count : partialCounts) {
            result += count;
        }

        return result;
    }

    private void waitForThreads(Thread[] threads) {
        for (Thread thread : threads) {
            try {
                thread.join();
            } catch (InterruptedException exception) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException("Thread was interrupted", exception);
            }
        }
    }

    private <T> void validateInput(CustomArrayList<T> collection, int threadCount) {
        if (collection == null) {
            throw new IllegalArgumentException("Collection must not be null");
        }

        if (threadCount <= 0) {
            throw new IllegalArgumentException("Thread count must be greater than zero");
        }
    }
}