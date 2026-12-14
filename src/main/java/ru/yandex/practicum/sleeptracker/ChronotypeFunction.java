package ru.yandex.practicum.sleeptracker;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ChronotypeFunction implements SleepAnalysisFunction {

    @Override
    public String apply(List<SleepingSession> sessions) {

        Map<LocalDate, List<SleepingSession>> nights = sessions.stream()
                .filter(s -> {
                    LocalDateTime nightStart = s.sleepStart.toLocalDate().atTime(LocalTime.MIDNIGHT);
                    LocalDateTime nightEnd = s.wakeUp.toLocalDate().atTime(LocalTime.of(6, 0));
                    return s.sleepStart.isBefore(nightEnd)
                            && s.wakeUp.isAfter(nightStart);
                })
                .collect(Collectors.groupingBy(s -> s.wakeUp.toLocalDate()));

        Map<Chronotype, Long> counts = nights.values().stream()
                .map(nightSessions -> {
                    LocalDateTime nightSleepStart = nightSessions.stream()
                            .map(s -> s.sleepStart)
                            .min(LocalDateTime::compareTo)
                            .orElseThrow();
                    LocalDateTime nightWakeUp = nightSessions.stream()
                            .map(s -> s.wakeUp)
                            .max(LocalDateTime::compareTo)
                            .orElseThrow();

                    LocalTime sleep = nightSleepStart.toLocalTime();
                    LocalTime wake = nightWakeUp.toLocalTime();

                    if (sleep.isAfter(LocalTime.of(23, 0))
                            && wake.isAfter(LocalTime.of(9, 0))) {
                        return Chronotype.OWL;
                    } else if (sleep.isBefore(LocalTime.of(22, 0))
                            && wake.isBefore(LocalTime.of(7, 0))) {
                        return Chronotype.LARK;
                    } else {
                        return Chronotype.DOVE;
                    }
                })
                .collect(Collectors.groupingBy(
                        chronotype -> chronotype,
                        Collectors.counting()
                ));

        long owls = counts.getOrDefault(Chronotype.OWL, 0L);
        long larks = counts.getOrDefault(Chronotype.LARK, 0L);
        long doves = counts.getOrDefault(Chronotype.DOVE, 0L);

        Chronotype result;

        if (owls > larks && owls > doves) {
            result = Chronotype.OWL;
        } else if (larks > owls && larks > doves) {
            result = Chronotype.LARK;
        } else {
            result = Chronotype.DOVE;
        }

        String chronotypeName = switch (result) {
            case OWL -> "Сова";
            case LARK -> "Жаворонок";
            case DOVE -> "Голубь";
        };

        return "Хронотип пользователя: " + chronotypeName;
    }
}