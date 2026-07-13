package ru.aston.sorting.menu;

import ru.aston.sorting.collection.CustomArrayList;
import ru.aston.sorting.comparator.*;
import ru.aston.sorting.input.DataInputService;
import ru.aston.sorting.model.*;
import ru.aston.sorting.output.FileOutputService;
import ru.aston.sorting.strategy.*;
import ru.aston.sorting.search.MultithreadElementCounter;

import java.lang.reflect.Field;
import java.util.*;
import java.util.function.Function;

public class MenuService {

    private final Scanner scanner = new Scanner(System.in);
    private final DataInputService dataInputService = new DataInputService();
    private final FileOutputService fileOutputService = new FileOutputService();
    private final Sorter<Object> sorter = new Sorter<>();

    private Class<?> selectedClass;
    private Comparator<?> selectedComparator;
    private SortStrategy<Object> selectedStrategy;
    private CustomArrayList<Object> currentCollection;
    private boolean useNumericSorting = false;
    private String selectedNumericField;

    public void start() {
        while (true) {
            try {
                displayMainMenu();
                int choice = getIntInput("Ваш выбор: ");

                switch (choice) {
                    case 1:
                        selectClass();
                        break;
                    case 2:
                        loadData();
                        break;
                    case 3:
                        selectSortStrategy();
                        break;
                    case 4:
                        selectNumericSortingOption();
                        break;
                    case 5:
                        sortAndSave();
                        break;
                    case 6:
                        displayCollection();
                        break;
                    case 7:
                        countElementOccurrences();
                        break;
                    case 0:
                        System.out.println("Выход из приложения...");
                        return;
                    default:
                        System.out.println("Неправильный выбор.");
                }
            } catch (Exception e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }
    }

    private void displayMainMenu() {
        System.out.println("\n" + "-".repeat(50));
        System.out.println("Главное меню");
        System.out.println("1. Выберите класс для сортировки (текущий: " +
                (selectedClass != null ? selectedClass.getSimpleName() : "Не выбран") + ")");
        System.out.println("2. Загрузить данные (текущий размер: " +
                (currentCollection != null ? currentCollection.size() : 0) + ")");
        System.out.println("3. Выберите стратегию сортировки");
        System.out.println("4. Настройка числовой сортировки (текущий статус: " +
                (useNumericSorting ? "ВКЛ" : "ВЫКЛ") +
                (selectedNumericField != null ? ", поле: " + selectedNumericField : "") + ")");
        System.out.println("5. Сортировать и сохранить в файл");
        System.out.println("6. Показать текущую коллекцию");
        System.out.println("7. Подсчитать количество вхождений элемента в коллекции");
        System.out.println("0. Выход");
        System.out.println("-".repeat(50));
    }

    private void selectClass() {
        System.out.println("\nВыбрать класс для сортировки:");
        System.out.println("1. AppUser");
        System.out.println("2. Barrel");
        System.out.println("3. Bus");
        System.out.println("4. Car");
        System.out.println("5. Student");

        int choice = getIntInput("Ваш выбор: ");

        switch (choice) {
            case 1:
                selectedClass = AppUser.class;
                selectedComparator = new AppUserComparator();
                System.out.println("Выбран: AppUser");
                break;
            case 2:
                selectedClass = Barrel.class;
                selectedComparator = new BarrelComparator();
                System.out.println("Выбран: Barrel");
                break;
            case 3:
                selectedClass = Bus.class;
                selectedComparator = new BusComparator();
                System.out.println("Выбран: Bus");
                break;
            case 4:
                selectedClass = Car.class;
                selectedComparator = new CarComparator();
                System.out.println("Выбран: Car");
                break;
            case 5:
                selectedClass = Student.class;
                selectedComparator = new StudentComparator();
                System.out.println("Выбран: Student");
                break;
            default:
                System.out.println("Неправильный выбор.");
                return;
        }

        currentCollection = null;
        useNumericSorting = false;
        selectedNumericField = null;
        selectedStrategy = null;
    }

    private void loadData() {
        if (selectedClass == null) {
            System.out.println("Сначала выберите класс (1)");
            return;
        }

        System.out.println("\nВыберите метод загрузки данных:");
        System.out.println("1. Из файла");
        System.out.println("2. Случайно");
        System.out.println("3. Вручную");

        int choice = getIntInput("Ваш выбор: ");
        DataInputService.InputType inputType;

        switch (choice) {
            case 1:
                inputType = DataInputService.InputType.FILE;
                break;
            case 2:
                inputType = DataInputService.InputType.RANDOM;
                break;
            case 3:
                inputType = DataInputService.InputType.MANUAL;
                break;
            default:
                System.out.println("Неверный выбор.");
                return;
        }

        int count = getIntInput("Выберите количество данных для загрузки: ");
        if (count <= 0) {
            System.out.println("Количество должно быть положительным.");
            return;
        }

        System.out.println("\nЗагрузка данных...");
        List<Object> data = (List<Object>) dataInputService.loadData(selectedClass, count, inputType);

        if (data.isEmpty()) {
            System.out.println("Нет данных для загрузки.");
            return;
        }

        currentCollection = new CustomArrayList<>();
        currentCollection.addAllFromStream(data.stream());

        System.out.println("Загружено " + currentCollection.size() + " объектов");
    }

    private void selectSortStrategy() {
        System.out.println("\nВыберите стратегию сортировки:");
        System.out.println("1. Сортировка пузырьком");
        System.out.println("2. Сортировка вставками");
        System.out.println("3. Сортировка выбором");
        System.out.println("4. Сортировка слиянием");

        int choice = getIntInput("Ваш выбор: ");

        switch (choice) {
            case 1:
                selectedStrategy = new BubbleSort<>();
                System.out.println("Выбрано: Сортировка пузырьком");
                break;
            case 2:
                selectedStrategy = new InsertionSort<>();
                System.out.println("Выбрано: Сортировка вставками");
                break;
            case 3:
                selectedStrategy = new SelectionSort<>();
                System.out.println("Выбрано: Сортировка выбором");
                break;
            case 4:
                selectedStrategy = new MergeSort<>();
                System.out.println("Выбрано: Сортировка слиянием");
                break;
            default:
                System.out.println("Неправильный выбор.");
        }
    }

    private void selectNumericSortingOption() {
        if (selectedClass == null) {
            System.out.println("Сначала выберите класс (1)");
            return;
        }

        System.out.println("\nНастройка числовой сортировки:");
        System.out.println("Текущий статус: " + (useNumericSorting ? "ВКЛ" : "ВЫКЛ"));
        System.out.println("1. Включить числовую сортировку");
        System.out.println("2. Выключить числовую сортировку");
        System.out.println("3. Выбрать числовое поле для сортировки");

        int choice = getIntInput("Ваш выбор: ");

        switch (choice) {
            case 1:
                if (selectedNumericField == null) {
                    System.out.println("Сначала выберите числовое поле (опция 3)");
                    return;
                }
                useNumericSorting = true;
                System.out.println("Числовая сортировка включена. Поле: " + selectedNumericField);
                break;
            case 2:
                useNumericSorting = false;
                System.out.println("Числовая сортировка выключена");
                break;
            case 3:
                selectNumericField();
                break;
            default:
                System.out.println("Неправильный выбор.");
        }
    }

    private void selectNumericField() {
        List<NumericFieldInfo> numericFields = getNumericFields(selectedClass);

        if (numericFields.isEmpty()) {
            System.out.println("У класса " + selectedClass.getSimpleName() + " нет числовых полей");
            return;
        }

        System.out.println("\nДоступные числовые поля:");
        for (int i = 0; i < numericFields.size(); i++) {
            System.out.println((i + 1) + ". " + numericFields.get(i));
        }

        int choice = getIntInput("Выберите поле: ");

        if (choice < 1 || choice > numericFields.size()) {
            System.out.println("Неправильный выбор.");
            return;
        }

        selectedNumericField = numericFields.get(choice - 1).getFieldName();
        System.out.println("Выбрано поле: " + selectedNumericField);

        useNumericSorting = true;
        System.out.println("Числовая сортировка автоматически включена");
    }

    private List<NumericFieldInfo> getNumericFields(Class<?> clazz) {
        List<NumericFieldInfo> numericFields = new ArrayList<>();

        Field[] fields = clazz.getDeclaredFields();
        for (Field field : fields) {
            Class<?> type = field.getType();
            if (isNumericType(type)) {
                numericFields.add(new NumericFieldInfo(
                        field.getName(),
                        type.getSimpleName()
                ));
            }
        }

        if (clazz.isRecord()) {
            for (Field field : clazz.getDeclaredFields()) {
                if (isNumericType(field.getType())) {
                    boolean exists = numericFields.stream()
                            .anyMatch(info -> info.getFieldName().equals(field.getName()));
                    if (!exists) {
                        numericFields.add(new NumericFieldInfo(
                                field.getName(),
                                field.getType().getSimpleName()
                        ));
                    }
                }
            }
        }

        return numericFields;
    }

    private boolean isNumericType(Class<?> type) {
        return type == int.class || type == Integer.class ||
                type == double.class || type == Double.class ||
                type == long.class || type == Long.class ||
                type == float.class || type == Float.class ||
                type == short.class || type == Short.class ||
                type == byte.class || type == Byte.class;
    }

    private Function<Object, Integer> createNumericExtractor(String fieldName) {
        return (obj) -> {
            try {
                Field field = findField(obj.getClass(), fieldName);
                field.setAccessible(true);
                Object value = field.get(obj);

                if (value instanceof Integer) {
                    return (Integer) value;
                } else if (value instanceof Double) {
                    return ((Double) value).intValue();
                } else if (value instanceof Long) {
                    return ((Long) value).intValue();
                } else if (value instanceof Float) {
                    return ((Float) value).intValue();
                } else if (value instanceof Short) {
                    return ((Short) value).intValue();
                } else if (value instanceof Byte) {
                    return ((Byte) value).intValue();
                } else {
                    throw new IllegalArgumentException("Поле " + fieldName +
                            " не является числовым");
                }
            } catch (Exception e) {
                throw new RuntimeException("Ошибка извлечения числа из поля: " + fieldName, e);
            }
        };
    }

    private Field findField(Class<?> clazz, String fieldName) throws NoSuchFieldException {
        Class<?> currentClass = clazz;
        while (currentClass != null && currentClass != Object.class) {
            try {
                return currentClass.getDeclaredField(fieldName);
            } catch (NoSuchFieldException e) {
                currentClass = currentClass.getSuperclass();
            }
        }
        throw new NoSuchFieldException("Поле '" + fieldName +
                "' Не найдено в классе " + clazz.getSimpleName());
    }

    private void sortAndSave() {
        if (selectedClass == null) {
            System.out.println("Сначала выберите класс (1)");
            return;
        }

        if (currentCollection == null || currentCollection.isEmpty()) {
            System.out.println("Сначала загрузите данные (2)");
            return;
        }

        if (selectedStrategy == null) {
            System.out.println("Сначала выберите стратегию сортировки (3)");
            return;
        }

        try {
            Object[] array = new Object[currentCollection.size()];
            for (int i = 0; i < currentCollection.size(); i++) {
                array[i] = currentCollection.get(i);
            }

            SortStrategy<Object> strategyToUse = selectedStrategy;

            if (useNumericSorting && selectedNumericField != null) {
                System.out.println("Используется числовая сортировка по полю: " + selectedNumericField);

                Function<Object, Integer> numericExtractor = createNumericExtractor(selectedNumericField);

                strategyToUse = new EvenSortAdapter<>(selectedStrategy, numericExtractor);
            } else {
                System.out.println("Используется стандартная сортировка");
            }

            System.out.println("Выполнение сортировки...");
            strategyToUse.sort(array, (Comparator<Object>) selectedComparator);

            currentCollection = new CustomArrayList<>();
            for (Object obj : array) {
                currentCollection.add(obj);
            }

            System.out.println("Сортировка выполнена");

            String title = "Отсортирована " + selectedClass.getSimpleName() + " коллекция";
            if (useNumericSorting) {
                title += " (числовая сортировка по полю: " + selectedNumericField + ")";
            }
            fileOutputService.appendCollection(title, currentCollection);

            System.out.println("Данные сохранены в файл: " +
                    ru.aston.sorting.util.Constants.DEFAULT_OUTPUT_FILE_PATH);

        } catch (Exception e) {
            System.out.println("Ошибка сортировки/сохранения: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private void displayCollection() {
        if (currentCollection == null || currentCollection.isEmpty()) {
            System.out.println("Коллекция пуста. Загрузите данные.");
            return;
        }

        System.out.println("КОЛЛЕКЦИЯ (" + currentCollection.size() + " объектов)");

        for (int i = 0; i < currentCollection.size(); i++) {
            System.out.println((i + 1) + ". " + currentCollection.get(i));
        }
        System.out.println("=".repeat(50));
    }

    private int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String input = scanner.nextLine().trim();
                if (input.isEmpty()) {
                    throw new NumberFormatException();
                }
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Введите правильный номер.");
            }
        }
    }

    private static class NumericFieldInfo {
        private final String fieldName;
        private final String fieldType;

        public NumericFieldInfo(String fieldName, String fieldType) {
            this.fieldName = fieldName;
            this.fieldType = fieldType;
        }

        public String getFieldName() {
            return fieldName;
        }

        public String getFieldType() {
            return fieldType;
        }

        @Override
        public String toString() {
            return fieldName + " (" + fieldType + ")";
        }
    }

    private void countElementOccurrences() {
        if (currentCollection == null || currentCollection.isEmpty()) {
            System.out.println("Сначала загрузите данные (2)");
            return;
        }

        displayCollection();

        int elementNumber = getIntInput("Введите номер элемента для подсчета: ");

        if (elementNumber < 1 || elementNumber > currentCollection.size()) {
            System.out.println("Неправильный номер элемента.");
            return;
        }

        int threadCount = getIntInput("Введите количество потоков: ");

        if (threadCount <= 0) {
            System.out.println("Количество потоков должно быть положительным.");
            return;
        }

        Object targetElement = currentCollection.get(elementNumber - 1);

        MultithreadElementCounter counter = new MultithreadElementCounter();
        counter.countAndPrint(currentCollection, targetElement, threadCount);
    }
}