package ru.yandex.practicum.sleeptracker;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Stream;

public class LogReader {
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yy HH:mm");

    public List<SleepingSession> read(String resourceName) throws IOException {
        if (resourceName.isEmpty()) {
            throw new IOException("Ресурс не найден: " + resourceName);
        }

        Path is = Path.of(resourceName);

        try (BufferedReader reader = Files.newBufferedReader(is, StandardCharsets.UTF_8)){
            Stream<String> lines = reader.lines();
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
        } catch (IOException e) {
            System.out.println("Ошибка чтения файла: " + e.getMessage());
            return List.of();
        }
    }
}
