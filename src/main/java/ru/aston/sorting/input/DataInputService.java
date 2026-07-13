package ru.aston.sorting.input;


import ru.aston.sorting.model.*;
import ru.aston.sorting.validation.*;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.node.ArrayNode;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class DataInputService {
    private final Scanner scanner = new Scanner(System.in);
    private final Random random = new Random();
    private final ObjectMapper objectMapper = new ObjectMapper();

    public <T> List<T> loadData(Class<T> clazz, int count, InputType inputType) {
        List<T> result = new ArrayList<>();

        switch (inputType) {
            case FILE:
                result = loadFromFile(clazz, count);
                break;
            case RANDOM:
                result = generateRandomData(clazz, count);
                break;
            case MANUAL:
                result = inputManually(clazz, count);
                break;
        }

        return result;
    }

    private <T> List<T> loadFromFile(Class<T> clazz, int count) {
        System.out.print("Введите путь к файлу: ");
        String filePath = scanner.nextLine().trim();

        try {
            String content = Files.readString(Path.of(filePath));
            return loadFromJson(clazz, content, count);
        } catch (IOException e) {
            System.out.println("Ошибка чтения файла: " + e.getMessage());
            return new ArrayList<>();
        } catch (Exception e) {
            System.out.println("Ошибка чтения JSON: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    private <T> List<T> loadFromJson(Class<T> clazz, String jsonContent, int count) throws IOException {
        List<T> result = new ArrayList<>();
        JsonNode rootNode = objectMapper.readTree(jsonContent);

        ArrayNode arrayNode;
        if (rootNode.isArray()) {
            arrayNode = (ArrayNode) rootNode;
        } else if (rootNode.has("data")) {
            arrayNode = (ArrayNode) rootNode.get("data");
        } else {
            try {
                Object obj = objectMapper.readValue(jsonContent, clazz);
                validateObject(obj);
                result.add((T) obj);
                System.out.println("Загружен 1 объект из JSON");
                return result;
            } catch (Exception e) {
                System.out.println("Неправильный JSON формат. Ожидается массив или объект с 'data' полем.");
                return result;
            }
        }

        int loaded = 0;
        for (JsonNode node : arrayNode) {
            if (loaded >= count) break;
            try {
                T obj = parseJsonNode(clazz, node);
                validateObject(obj);
                result.add(obj);
                loaded++;
            } catch (Exception e) {
                System.out.println("Пропуск неправильного объекта: " + e.getMessage());
            }
        }

        System.out.println("Загружено " + result.size() + " объектов из JSON файла");
        return result;
    }

    private <T> T parseJsonNode(Class<T> clazz, JsonNode node) {
        if (clazz == AppUser.class) {
            return (T) AppUser.builder()
                    .name(node.get("name").asText())
                    .password(node.get("password").asText())
                    .email(node.get("email").asText())
                    .build();
        } else if (clazz == Barrel.class) {
            return (T) Barrel.builder()
                    .volume(node.get("volume").asDouble())
                    .storedMaterial(node.get("storedMaterial").asText())
                    .material(node.get("material").asText())
                    .build();
        } else if (clazz == Bus.class) {
            return (T) Bus.builder()
                    .number(node.get("number").asText())
                    .model(node.get("model").asText())
                    .mileage(node.get("mileage").asInt())
                    .build();
        } else if (clazz == Car.class) {
            return (T) Car.builder()
                    .power(node.get("power").asInt())
                    .model(node.get("model").asText())
                    .year(node.get("year").asInt())
                    .build();
        } else if (clazz == Student.class) {
            return (T) Student.builder()
                    .groupNumber(node.get("groupNumber").asText())
                    .averageGrade(node.get("averageGrade").asDouble())
                    .recordBookNumber(node.get("recordBookNumber").asText())
                    .build();
        }

        throw new IllegalArgumentException("Неподерживаемый класс: " + clazz);
    }

    private <T> List<T> generateRandomData(Class<T> clazz, int count) {
        List<T> result = new ArrayList<>();
        int generated = 0;

        while (generated < count) {
            try {
                T obj = generateRandomObject(clazz);
                validateObject(obj);
                result.add(obj);
                generated++;
            } catch (ValidationException e) {
            }
        }

        System.out.println("Сгенерировано " + result.size() + " случайных объектов");
        return result;
    }

    private <T> T generateRandomObject(Class<T> clazz) {
        if (clazz == AppUser.class) {
            return (T) AppUser.builder()
                    .name("User" + random.nextInt(1000))
                    .password(generateRandomPassword())
                    .email("user" + random.nextInt(1000) + "@example.com")
                    .build();
        } else if (clazz == Barrel.class) {
            return (T) Barrel.builder()
                    .volume(10 + random.nextDouble() * 100)
                    .storedMaterial(new String[]{"Oil", "Water", "Wine", "Beer", "Chemicals"}[random.nextInt(5)])
                    .material(new String[]{"Metal", "Wood", "Plastic", "Glass"}[random.nextInt(4)])
                    .build();
        } else if (clazz == Bus.class) {
            return (T) Bus.builder()
                    .number("A" + (100 + random.nextInt(900)))
                    .model(new String[]{"Mercedes", "Volvo", "Scania", "MAN", "Ikarus"}[random.nextInt(5)])
                    .mileage(random.nextInt(200000))
                    .build();
        } else if (clazz == Car.class) {
            return (T) Car.builder()
                    .power(50 + random.nextInt(450))
                    .model(new String[]{"Toyota", "BMW", "Audi", "Mercedes", "Volkswagen", "Ford"}[random.nextInt(6)])
                    .year(2000 + random.nextInt(26))
                    .build();
        } else if (clazz == Student.class) {
            return (T) Student.builder()
                    .groupNumber("Group-" + (1 + random.nextInt(10)))
                    .averageGrade(2.0 + random.nextDouble() * 3.0)
                    .recordBookNumber("RB-" + (10000 + random.nextInt(90000)))
                    .build();
        }

        throw new IllegalArgumentException("Неподерживаемый класс: " + clazz);
    }

    private String generateRandomPassword() {
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789!@#$%";
        StringBuilder password = new StringBuilder();
        for (int i = 0; i < 8; i++) {
            password.append(chars.charAt(random.nextInt(chars.length())));
        }
        return password.toString();
    }

    private <T> List<T> inputManually(Class<T> clazz, int count) {
        List<T> result = new ArrayList<>();
        int entered = 0;

        while (entered < count) {
            System.out.println("\nВведите объект #" + (entered + 1) + ":");

            if (clazz == AppUser.class) {
                System.out.println("Формат: имя, пароль, email");
                System.out.println("Пример: John Doe, SecurePass123!, john@example.com");
            } else if (clazz == Barrel.class) {
                System.out.println("Формат: Объем, Хранимый материал, Материал");
                System.out.println("Пример: 50.5, Oil, Metal");
            } else if (clazz == Bus.class) {
                System.out.println("Формат: Номер, Модель, Литраж");
                System.out.println("Пример: A123, Mercedes, 45000");
            } else if (clazz == Car.class) {
                System.out.println("Формат: Мощность, Модель, Год");
                System.out.println("Пример: 150, Toyota Camry, 2020");
            } else if (clazz == Student.class) {
                System.out.println("Формат: Номер группы, Средний балл, Номер зачетной книжки");
                System.out.println("Пример: А101, 4.5, RB-12345");
            }

            System.out.print("Введите колличество: ");
            String input = scanner.nextLine().trim();

            try {
                T obj = parseManualInput(clazz, input);
                validateObject(obj);
                result.add(obj);
                entered++;
                System.out.println("Объект добавлен");
            } catch (ValidationException e) {
                System.out.println("Ошибка валидации: " + e.getMessage());
                System.out.println("Попробуйте заново.");
            } catch (Exception e) {
                System.out.println("Неправильный формат: " + e.getMessage());
                System.out.println("Попробуйте заново.");
            }
        }

        System.out.println("Создано " + result.size() + " объектов");
        return result;
    }

    private <T> T parseManualInput(Class<T> clazz, String input) {
        String[] parts = input.split(",");

        if (parts.length != 3) {
            throw new IllegalArgumentException("Ожидается 3 значения");
        }

        if (clazz == AppUser.class) {
            return (T) AppUser.builder()
                    .name(parts[0].trim())
                    .password(parts[1].trim())
                    .email(parts[2].trim())
                    .build();
        } else if (clazz == Barrel.class) {
            return (T) Barrel.builder()
                    .volume(Double.parseDouble(parts[0].trim()))
                    .storedMaterial(parts[1].trim())
                    .material(parts[2].trim())
                    .build();
        } else if (clazz == Bus.class) {
            return (T) Bus.builder()
                    .number(parts[0].trim())
                    .model(parts[1].trim())
                    .mileage(Integer.parseInt(parts[2].trim()))
                    .build();
        } else if (clazz == Car.class) {
            return (T) Car.builder()
                    .power(Integer.parseInt(parts[0].trim()))
                    .model(parts[1].trim())
                    .year(Integer.parseInt(parts[2].trim()))
                    .build();
        } else if (clazz == Student.class) {
            return (T) Student.builder()
                    .groupNumber(parts[0].trim())
                    .averageGrade(Double.parseDouble(parts[1].trim()))
                    .recordBookNumber(parts[2].trim())
                    .build();
        }

        throw new IllegalArgumentException("Неподерживаемый класс: " + clazz);
    }

    private <T> void validateObject(T obj) {
        if (obj instanceof AppUser) {
            new AppUserValidator().validate((AppUser) obj);
        } else if (obj instanceof Barrel) {
            new BarrelValidator().validate((Barrel) obj);
        } else if (obj instanceof Bus) {
            new BusValidator().validate((Bus) obj);
        } else if (obj instanceof Car) {
            new CarValidator().validate((Car) obj);
        } else if (obj instanceof Student) {
            new StudentValidator().validate((Student) obj);
        }
    }

    public enum InputType {
        FILE, RANDOM, MANUAL
    }
}