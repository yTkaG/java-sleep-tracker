package ru.yandex.practicum.sleeptracker;

import java.time.LocalTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ChronotypeFunction implements SleepAnalysisFunction {

    @Override
    public String apply(List<SleepingSession> sessions) {

        Map<Chronotype, Long> counts = sessions.stream()
                .filter(s -> !s.sleepStart.toLocalDate()
                        .equals(s.wakeUp.toLocalDate()) || s.sleepStart.toLocalTime().isBefore(LocalTime.of(7, 0))
                        || !s.sleepStart.toLocalTime().isBefore(LocalTime.of(18, 0)))
                .map(s -> {
                    LocalTime sleep = s.sleepStart.toLocalTime();
                    LocalTime wake = s.wakeUp.toLocalTime();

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