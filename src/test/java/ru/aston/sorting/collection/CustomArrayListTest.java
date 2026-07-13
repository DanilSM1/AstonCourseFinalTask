package ru.aston.sorting.collection;

import org.junit.jupiter.api.Test;
import ru.aston.sorting.model.Car;

import static org.junit.jupiter.api.Assertions.*;

class CustomArrayListTest {

    @Test
    void shouldAddAndGetElement() {
        CustomArrayList<String> list = new CustomArrayList<>();
        list.add("Hello");

        assertEquals(1, list.size());
        assertEquals("Hello", list.get(0));
    }

    @Test
    void shouldAutoGrowCapacity() {
        CustomArrayList<Integer> list = new CustomArrayList<>();
        for (int i = 0; i < 100; i++) {
            list.add(i);
        }

        assertEquals(100, list.size());
        assertEquals(99, list.get(99));
    }

    @Test
    void shouldReturnCorrectSize() {
        CustomArrayList<Double> list = new CustomArrayList<>();
        assertEquals(0, list.size());

        list.add(1.0);
        list.add(2.0);
        assertEquals(2, list.size());
    }

    @Test
    void shouldReturnTrueWhenEmpty() {
        CustomArrayList<String> list = new CustomArrayList<>();
        assertTrue(list.isEmpty());

        list.add("test");
        assertFalse(list.isEmpty());
    }

    @Test
    void shouldClearCollection() {
        CustomArrayList<String> list = new CustomArrayList<>();
        list.add("one");
        list.add("two");

        list.clear();

        assertEquals(0, list.size());
        assertTrue(list.isEmpty());
    }

    @Test
    void shouldThrowExceptionForInvalidIndex() {
        CustomArrayList<String> list = new CustomArrayList<>();
        list.add("test");

        assertThrows(IndexOutOfBoundsException.class, () -> list.get(-1));
        assertThrows(IndexOutOfBoundsException.class, () -> list.get(1));
    }

    @Test
    void shouldConvertToArray() {
        CustomArrayList<String> list = new CustomArrayList<>();
        list.add("one");
        list.add("two");
        list.add("three");

        String[] array = list.toArray(new String[0]);

        assertEquals(3, array.length);
        assertEquals("one", array[0]);
        assertEquals("two", array[1]);
        assertEquals("three", array[2]);
    }

    @Test
    void shouldStoreDifferentTypes() {
        CustomArrayList<Object> list = new CustomArrayList<>();
        list.add("String");
        list.add(123);
        list.add(3.14);
        list.add(Car.builder().power(150).model("Toyota").year(2020).build());

        assertEquals(4, list.size());
        assertEquals("String", list.get(0));
        assertEquals(123, list.get(1));
        assertEquals(3.14, list.get(2));
        assertTrue(list.get(3) instanceof Car);
    }
}