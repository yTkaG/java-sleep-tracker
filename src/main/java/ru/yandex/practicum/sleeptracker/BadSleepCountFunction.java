package ru.yandex.practicum.sleeptracker;

import java.util.List;

public class BadSleepCountFunction implements SleepAnalysisFunction {

    @Override
    public String apply(List<SleepingSession> sessions) {
        long badCount = sessions.stream()
                .filter(s -> s.quality == SleepQuality.BAD)
                .count();

        return "Количество сессий с плохим качеством сна: " + badCount;
    }
}
