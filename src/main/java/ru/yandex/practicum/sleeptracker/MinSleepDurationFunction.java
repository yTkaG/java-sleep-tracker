package ru.yandex.practicum.sleeptracker;

import java.time.Duration;
import java.util.List;

public class MinSleepDurationFunction implements SleepAnalysisFunction {

    @Override
    public String apply(List<SleepingSession> sessions) {

        long minutes = sessions.stream()
                .mapToLong(s -> Duration.between(s.sleepStart, s.wakeUp).toMinutes())
                .min()
                .orElse(0);

        return "Минимальная продолжительность сна: " + minutes + " минут";
    }
}
