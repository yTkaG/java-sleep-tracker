package ru.yandex.practicum.sleeptracker;

import java.time.Duration;
import java.util.List;

public class AvgSleepDurationFunction implements SleepAnalysisFunction {

    @Override
    public String apply(List<SleepingSession> sessions) {

        double minutes = sessions.stream()
                .mapToLong(s -> Duration.between(s.sleepStart, s.wakeUp).toMinutes())
                .average()
                .orElse(0.0);

        return "Средняя продолжительность сна: " + String.format("%.2f", minutes) + " минут";
    }
}