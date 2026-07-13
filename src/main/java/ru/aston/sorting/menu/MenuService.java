package ru.aston.sorting.menu;

import ru.aston.sorting.collection.CustomArrayList;
import ru.aston.sorting.comparator.*;
import ru.aston.sorting.input.DataInputService;
import ru.aston.sorting.model.*;
import ru.aston.sorting.output.FileOutputService;
import ru.aston.sorting.strategy.*;

import java.lang.reflect.Field;
import java.util.*;

public class MenuService {

    private final Scanner scanner = new Scanner(System.in);
    private final DataInputService dataInputService = new DataInputService();
    private final FileOutputService fileOutputService = new FileOutputService();
    private final Sorter<Object> sorter = new Sorter<>();

    private Class<?> selectedClass;
    private Comparator<?> selectedComparator;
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
        for (Object obj : data) {
            currentCollection.add(obj);
        }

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
                sorter.setSortStrategy(new BubbleSort<>());
                System.out.println("Выбрано: Сортировка пузырьком");
                break;
            case 2:
                sorter.setSortStrategy(new InsertionSort<>());
                System.out.println("Выбрано: Сортировка вставками");
                break;
            case 3:
                sorter.setSortStrategy(new SelectionSort<>());
                System.out.println("Выбрано: Сортировка выбором");
                break;
            case 4:
                sorter.setSortStrategy(new MergeSort<>());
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
        System.out.println("✓ Выбрано поле: " + selectedNumericField);

        // Автоматически включаем числовую сортировку
        useNumericSorting = true;
        System.out.println("✓ Числовая сортировка автоматически включена");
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
                    numericFields.add(new NumericFieldInfo(
                            field.getName(),
                            field.getType().getSimpleName()
                    ));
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

    private void sortAndSave() {
        if (selectedClass == null) {
            System.out.println("Сначала выберите класс (1)");
            return;
        }

        if (currentCollection == null || currentCollection.isEmpty()) {
            System.out.println("Сначала загрузите данные (2)");
            return;
        }

        try {
            Object[] array = new Object[currentCollection.size()];
            for (int i = 0; i < currentCollection.size(); i++) {
                array[i] = currentCollection.get(i);
            }

            Comparator<Object> comparator;

            if (useNumericSorting && selectedNumericField != null) {
                System.out.println("Используется числовая сортировка по полю: " + selectedNumericField);
                comparator = new NumericFieldComparatorDecorator<>(
                        (Comparator<Object>) selectedComparator,
                        (Class<Object>) selectedClass,
                        selectedNumericField
                );
            } else {
                System.out.println("Используется стандартная сортировка");
                comparator = (Comparator<Object>) selectedComparator;
            }

            System.out.println("Сортировка...");
            sorter.sort(array, comparator);

            currentCollection = new CustomArrayList<>();
            for (Object obj : array) {
                currentCollection.add(obj);
            }

            System.out.println("✓ Сортировка выполнена");

            String title = "Отсортирована " + selectedClass.getSimpleName() + " коллекция";
            if (useNumericSorting) {
                title += " (числовая сортировка по полю: " + selectedNumericField + ")";
            }
            fileOutputService.appendCollection(title, currentCollection);

            System.out.println("✓ Данные сохранены в файл: " +
                    ru.aston.sorting.util.Constants.DEFAULT_OUTPUT_FILE_PATH);

        } catch (Exception e) {
            System.out.println("Ошибка сортировки/сохранения: " + e.getMessage());
        }
    }

    private void displayCollection() {
        if (currentCollection == null || currentCollection.isEmpty()) {
            System.out.println("Коллекция пуста. Загрузите данные.");
            return;
        }

        System.out.println("\n" + "=".repeat(50));
        System.out.println("КОЛЛЕКЦИЯ (" + currentCollection.size() + " объектов)");
        System.out.println("=".repeat(50));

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
}