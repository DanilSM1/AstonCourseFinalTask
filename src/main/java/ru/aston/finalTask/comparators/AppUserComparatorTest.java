package ru.aston.finalTask.comparators;

import org.junit.jupiter.api.Test;
import ru.aston.sorting.model.AppUser;

import static org.junit.jupiter.api.Assertions.*;

class AppUserComparatorTest {

    private final AppUserComparator comparator = new AppUserComparator();

    @Test
    void shouldCompareAppUsers() {
        AppUser user1 = AppUser.builder()
                .name("Anna")
                .email("anna@gmail.com")
                .password("12345")
                .build();

        AppUser user2 = AppUser.builder()
                .name("Maria")
                .email("maria@gmail.com")
                .password("54321")
                .build();

        assertTrue(comparator.compare(user1, user2) < 0);
    }

    @Test
    void shouldReturnZeroForEqualAppUsers() {
        AppUser user1 = AppUser.builder()
                .name("Anna")
                .email("anna@gmail.com")
                .password("12345")
                .build();

        AppUser user2 = AppUser.builder()
                .name("Anna")
                .email("anna@gmail.com")
                .password("12345")
                .build();

        assertEquals(0, comparator.compare(user1, user2));
    }
}