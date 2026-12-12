package ru.yandex.practicum.sleeptracker;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class SleepTrackerApp {

    private final List<SleepAnalysisFunction> functions = new ArrayList<>();

    public SleepTrackerApp() {
        functions.add(new TotalSleepSessionsFunction());
    }

    public static void main(String[] args) {

        List<SleepingSession> sleepingSessions = new LogReader().read("/sleep_log.txt");

        SleepTrackerApp app = new SleepTrackerApp();
        app.functions.stream()
                .map(function -> function.apply(sleepingSessions))
                .forEach(System.out::println);
    }
}