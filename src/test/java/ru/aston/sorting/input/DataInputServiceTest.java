package ru.aston.sorting.input;

import org.junit.jupiter.api.Test;
import ru.aston.sorting.model.*;

import static org.junit.jupiter.api.Assertions.*;

class DataInputServiceTest {

    private final DataInputService service = new DataInputService();

    @Test
    void shouldGenerateRandomCar() {
        Car car = (Car) service.generateRandomObject(Car.class);

        assertNotNull(car);
        assertTrue(car.power() >= 50 && car.power() < 500);
        assertNotNull(car.model());
        assertTrue(car.year() >= 2000 && car.year() < 2026);
    }

    @Test
    void shouldGenerateRandomAppUser() {
        AppUser user = (AppUser) service.generateRandomObject(AppUser.class);

        assertNotNull(user);
        assertNotNull(user.name());
        assertNotNull(user.password());
        assertTrue(user.password().length() >= 8);
        assertNotNull(user.email());
        assertTrue(user.email().contains("@"));
    }

    @Test
    void shouldGenerateRandomBus() {
        Bus bus = (Bus) service.generateRandomObject(Bus.class);

        assertNotNull(bus);
        assertNotNull(bus.number());
        assertNotNull(bus.model());
        assertTrue(bus.mileage() >= 0 && bus.mileage() < 200000);
    }

    @Test
    void shouldGenerateRandomBarrel() {
        Barrel barrel = (Barrel) service.generateRandomObject(Barrel.class);

        assertNotNull(barrel);
        assertTrue(barrel.volume() >= 10 && barrel.volume() < 110);
        assertNotNull(barrel.storedMaterial());
        assertNotNull(barrel.material());
    }

    @Test
    void shouldGenerateRandomStudent() {
        Student student = (Student) service.generateRandomObject(Student.class);

        assertNotNull(student);
        assertNotNull(student.groupNumber());
        assertTrue(student.averageGrade() >= 2.0 && student.averageGrade() < 5.0);
        assertNotNull(student.recordBookNumber());
    }

    @Test
    void shouldThrowExceptionForUnsupportedClass() {
        assertThrows(IllegalArgumentException.class,
                () -> service.generateRandomObject(String.class));
    }

    @Test
    void shouldValidateAppUser() {
        AppUser validUser = AppUser.builder()
                .name("John")
                .password("password123")
                .email("john@example.com")
                .build();

        assertDoesNotThrow(() -> service.validateObject(validUser));

        AppUser invalidUser = AppUser.builder()
                .name("")
                .password("123")
                .email("invalid")
                .build();

        assertThrows(RuntimeException.class, () -> service.validateObject(invalidUser));
    }
}