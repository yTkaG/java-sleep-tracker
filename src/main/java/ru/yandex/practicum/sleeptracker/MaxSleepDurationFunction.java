package ru.yandex.practicum.sleeptracker;

import java.time.Duration;
import java.util.List;

public class MaxSleepDurationFunction implements SleepAnalysisFunction {

    @Override
    public String apply(List<SleepingSession> sessions) {

        long minutes = sessions.stream()
                .mapToLong(s -> Duration.between(s.sleepStart, s.wakeUp).toMinutes())
                .max()
                .orElse(0);

        return "Максимальная продолжительность сна: " + minutes + " минут";
    }
}