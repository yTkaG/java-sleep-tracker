package ru.yandex.practicum.sleeptracker;

import java.util.List;

public class SleepTrackerApp {

    static private final List<SleepAnalysisFunction> functions = List.of(
            new TotalSleepSessionsFunction(),
            new MinSleepDurationFunction(),
            new MaxSleepDurationFunction(),
            new AvgSleepDurationFunction(),
            new BadSleepCountFunction(),
            new CountSleeplessNights(),
            new ChronotypeFunction()
    );

    public static void main(String[] args) {

        List<SleepingSession> sleepingSessions = new LogReader().read("/sleep_log.txt");

        functions.stream()
                .map(function -> function.apply(sleepingSessions))
                .forEach(System.out::println);
    }
}