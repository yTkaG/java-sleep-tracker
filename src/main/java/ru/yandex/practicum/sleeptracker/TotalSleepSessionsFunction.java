package ru.yandex.practicum.sleeptracker;

import java.util.List;

public class TotalSleepSessionsFunction implements SleepAnalysisFunction {

    @Override
    public String apply(List<SleepingSession> sessions) {
        return "Всего сессий сна за период: " + sessions.size();
    }
}
