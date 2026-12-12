package ru.yandex.practicum.sleeptracker;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

public class LogReader {
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yy HH:mm");

    public List<SleepingSession> read(String resourceName) {
        try (InputStream is = LogReader.class.getResourceAsStream(resourceName)) {
            if (is == null) {
                System.out.println("Ресурс не найден: " + resourceName);
                return List.of();
            }
            try (BufferedReader reader = new BufferedReader(
                    new InputStreamReader(is, "UTF8"));
                    Stream<String> lines = reader.lines()) {
                return lines
                        .map(String::trim)
                        .filter(line -> !line.isEmpty())
                        .map(line -> {
                            String[] parts = line.split(";");
                            return new SleepingSession(
                                    LocalDateTime.parse(parts[0].trim(), formatter),
                                    LocalDateTime.parse(parts[1].trim(), formatter),
                                    SleepQuality.valueOf(parts[2].trim())
                            );
                        })
                        .toList();
            }
        } catch (IOException e) {
            System.out.println("Ошибка чтения файла: " + e.getMessage());
            return List.of();
        }
    }
}
