package ru.aston.sorting.output;

import ru.aston.sorting.collection.CustomArrayList;
import ru.aston.sorting.util.Constants;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

import static java.nio.file.StandardOpenOption.APPEND;
import static java.nio.file.StandardOpenOption.CREATE;

public class FileOutputService {

    public <T> void appendCollection(String title, CustomArrayList<T> collection) {
        appendCollection(Constants.DEFAULT_OUTPUT_FILE_PATH, title, collection);
    }

    public <T> void appendCollection(String filePath, String title, CustomArrayList<T> collection) {
        StringBuilder builder = new StringBuilder();

        builder.append(System.lineSeparator())
                .append(Constants.SECTION_SEPARATOR)
                .append(System.lineSeparator())
                .append(title)
                .append(System.lineSeparator())
                .append(Constants.SECTION_SEPARATOR)
                .append(System.lineSeparator());

        for (int index = 0; index < collection.size(); index++) {
            builder.append(collection.get(index))
                    .append(System.lineSeparator());
        }

        appendToFile(filePath, builder.toString());
    }

    public <T> void appendFoundValue(String title, T value) {
        appendFoundValue(Constants.DEFAULT_OUTPUT_FILE_PATH, title, value);
    }

    public <T> void appendFoundValue(String filePath, String title, T value) {
        String text = System.lineSeparator()
                + Constants.SECTION_SEPARATOR
                + System.lineSeparator()
                + title
                + System.lineSeparator()
                + Constants.SECTION_SEPARATOR
                + System.lineSeparator()
                + value
                + System.lineSeparator();

        appendToFile(filePath, text);
    }

    private void appendToFile(String filePath, String text) {
        try {
            Path path = Path.of(filePath);

            if (path.getParent() != null) {
                Files.createDirectories(path.getParent());
            }

            Files.writeString(
                    path,
                    text,
                    StandardCharsets.UTF_8,
                    CREATE,
                    APPEND
            );
        } catch (IOException exception) {
            throw new FileOutputException("Failed to write data to file", exception);
        }
    }
}
