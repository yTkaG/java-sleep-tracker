package ru.yandex.practicum.sleeptracker;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.stream.LongStream;

public class CountSleeplessNights implements SleepAnalysisFunction {

    @Override
    public String apply(List<SleepingSession> sessions) {
        if (sessions.isEmpty()) {
            return "Количество бессонных ночей: 0";
        }

        LocalDate firstDate = sessions.stream()
                .map(session -> session.sleepStart.toLocalDate())
                .min(LocalDate::compareTo)
                .orElseThrow();

        LocalDate lastDate = sessions.stream()
                .map(session -> session.wakeUp.toLocalDate())
                .max(LocalDate::compareTo)
                .orElseThrow();

        long totalNights = ChronoUnit.DAYS.between(firstDate, lastDate);

        long index = 1;

        LocalTime time = sessions.stream()
                .map(session -> session.sleepStart)
                .min(LocalDateTime::compareTo)
                .orElseThrow()
                .toLocalTime();

        if (time.isBefore(LocalTime.NOON)) {
            index = 0;
        }

        long sleeplessNights = LongStream.rangeClosed(index, totalNights)
                .mapToObj(firstDate::plusDays)
                .filter(nightDate -> sessions.stream()
                        .noneMatch(session -> {
                            LocalDateTime nightStart = nightDate.atTime(LocalTime.MIDNIGHT);
                            LocalDateTime nightEnd = nightDate.atTime(LocalTime.of(6, 0));
                            return session.sleepStart.isBefore(nightEnd)
                                    && session.wakeUp.isAfter(nightStart);
                        }))
                .count();

        return "Количество бессонных ночей: " + sleeplessNights;
    }
}