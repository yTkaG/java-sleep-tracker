package ru.yandex.practicum.sleeptracker;

import java.io.IOException;
import java.util.List;

public class SleepTrackerApp {

    private static final List<SleepAnalysisFunction> functions = List.of(
            new TotalSleepSessionsFunction(),
            new MinSleepDurationFunction(),
            new MaxSleepDurationFunction(),
            new AvgSleepDurationFunction(),
            new BadSleepCountFunction(),
            new CountSleeplessNights(),
            new ChronotypeFunction()
    );

    public static void main(String[] args) {

        if (args.length == 0) {
            System.out.println("Ошибка чтения лога сна\n" +
                    "Для передачи лога укажите его путь к файлу");
            return;
        }

        List<SleepingSession> sleepingSessions;

        try {
            sleepingSessions = new LogReader().read(args[0]);
        } catch (IOException e) {
            System.out.println(e.getMessage());
            return;
        }

        functions.stream()
                .map(function -> function.apply(sleepingSessions))
                .forEach(System.out::println);
    }
}