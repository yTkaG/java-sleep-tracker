package ru.yandex.practicum.sleeptracker;

import java.util.List;

@FunctionalInterface
public interface SleepAnalysisFunction {
    String apply(List<SleepingSession> sessions);
}