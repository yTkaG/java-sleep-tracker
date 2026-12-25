package ru.yandex.practicum.sleeptracker;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SleepTrackerAppTest {

    //TotalSleepSessionsFunction

    @Test
    void shouldReturnZeroWhenTotalSessionsAreEmpty() {
        assertEquals(
                "Всего сессий сна за период: 0",
                new TotalSleepSessionsFunction().apply(List.of())
        );
    }

    @Test
    void shouldCountSleepSessions() {
        List<SleepingSession> sessions = List.of(
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 1, 23, 0),
                        LocalDateTime.of(2025, 10, 2, 7, 0),
                        SleepQuality.GOOD
                ),
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 2, 23, 0),
                        LocalDateTime.of(2025, 10, 3, 7, 0),
                        SleepQuality.NORMAL
                )
        );

        assertEquals(
                "Всего сессий сна за период: 2",
                new TotalSleepSessionsFunction().apply(sessions)
        );
    }

    //MinSleepDurationFunction

    @Test
    void shouldReturnZeroForMinimumWhenSessionsAreEmpty() {
        assertEquals(
                "Минимальная продолжительность сна: 0 минут",
                new MinSleepDurationFunction().apply(List.of())
        );
    }

    @Test
    void shouldCalculateMinimumSleepDuration() {
        List<SleepingSession> sessions = List.of(
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 1, 23, 0),
                        LocalDateTime.of(2025, 10, 2, 7, 0),
                        SleepQuality.GOOD
                ),
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 2, 23, 0),
                        LocalDateTime.of(2025, 10, 3, 5, 30),
                        SleepQuality.BAD
                )
        );

        assertEquals(
                "Минимальная продолжительность сна: 390 минут",
                new MinSleepDurationFunction().apply(sessions)
        );
    }

    //MaxSleepDurationFunction

    @Test
    void shouldReturnZeroForMaximumWhenSessionsAreEmpty() {
        assertEquals(
                "Максимальная продолжительность сна: 0 минут",
                new MaxSleepDurationFunction().apply(List.of())
        );
    }

    @Test
    void shouldCalculateMaximumSleepDuration() {
        List<SleepingSession> sessions = List.of(
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 1, 23, 0),
                        LocalDateTime.of(2025, 10, 2, 6, 0),
                        SleepQuality.GOOD
                ),
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 2, 22, 0),
                        LocalDateTime.of(2025, 10, 3, 8, 30),
                        SleepQuality.GOOD
                )
        );

        assertEquals(
                "Максимальная продолжительность сна: 630 минут",
                new MaxSleepDurationFunction().apply(sessions)
        );
    }

    //AvgSleepDurationFunction

    @Test
    void shouldReturnZeroForAverageWhenSessionsAreEmpty() {
        double minutes = 0.0;
        assertEquals(
                "Средняя продолжительность сна: " + String.format("%.2f", minutes) + " минут",
                new AvgSleepDurationFunction().apply(List.of())
        );
    }

    @Test
    void shouldCalculateAverageSleepDuration() {
        List<SleepingSession> sessions = List.of(
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 1, 23, 0),
                        LocalDateTime.of(2025, 10, 2, 7, 0),
                        SleepQuality.GOOD
                ),
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 2, 23, 0),
                        LocalDateTime.of(2025, 10, 3, 6, 0),
                        SleepQuality.NORMAL
                )
        );

        String expected = String.format(
                Locale.getDefault(),
                "Средняя продолжительность сна: %.2f минут",
                450.0
        );

        assertEquals(
                expected,
                new AvgSleepDurationFunction().apply(sessions)
        );
    }

    //BadSleepCountFunction

    @Test
    void shouldReturnZeroWhenThereAreNoBadSessions() {
        List<SleepingSession> sessions = List.of(
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 1, 23, 0),
                        LocalDateTime.of(2025, 10, 2, 7, 0),
                        SleepQuality.GOOD
                ),
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 2, 23, 0),
                        LocalDateTime.of(2025, 10, 3, 7, 0),
                        SleepQuality.NORMAL
                )
        );

        assertEquals(
                "Количество сессий с плохим качеством сна: 0",
                new BadSleepCountFunction().apply(sessions)
        );
    }

    @Test
    void shouldCountOnlyBadSessions() {
        List<SleepingSession> sessions = List.of(
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 1, 23, 0),
                        LocalDateTime.of(2025, 10, 2, 7, 0),
                        SleepQuality.BAD
                ),
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 2, 23, 0),
                        LocalDateTime.of(2025, 10, 3, 7, 0),
                        SleepQuality.GOOD
                ),
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 3, 23, 0),
                        LocalDateTime.of(2025, 10, 4, 7, 0),
                        SleepQuality.BAD
                )
        );

        assertEquals(
                "Количество сессий с плохим качеством сна: 2",
                new BadSleepCountFunction().apply(sessions)
        );
    }

    //CountSleeplessNights

    @Test
    void shouldReturnZeroWhenSleeplessSessionsAreEmpty() {
        assertEquals(
                "Количество бессонных ночей: 0",
                new CountSleeplessNights().apply(List.of())
        );
    }

    @Test
    void shouldReturnZeroForOneNightOfSleep() {
        List<SleepingSession> sessions = List.of(
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 1, 23, 0),
                        LocalDateTime.of(2025, 10, 2, 7, 0),
                        SleepQuality.GOOD
                )
        );

        assertEquals(
                "Количество бессонных ночей: 0",
                new CountSleeplessNights().apply(sessions)
        );
    }

    @Test
    void shouldReturnOneSleepBeforeNOON() {
        List<SleepingSession> sessions = List.of(
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 1, 7, 0),
                        LocalDateTime.of(2025, 10, 2, 11, 0),
                        SleepQuality.GOOD
                )
        );

        assertEquals(
                "Количество бессонных ночей: 1",
                new CountSleeplessNights().apply(sessions)
        );
    }

    @Test
    void shouldReturnZeroForConsecutiveNights() {
        List<SleepingSession> sessions = List.of(
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 1, 23, 0),
                        LocalDateTime.of(2025, 10, 2, 7, 0),
                        SleepQuality.GOOD
                ),
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 2, 23, 0),
                        LocalDateTime.of(2025, 10, 3, 7, 0),
                        SleepQuality.GOOD
                )
        );

        assertEquals(
                "Количество бессонных ночей: 0",
                new CountSleeplessNights().apply(sessions)
        );
    }

    @Test
    void shouldCountOneSleeplessNightBetweenSessions() {
        List<SleepingSession> sessions = List.of(
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 1, 23, 0),
                        LocalDateTime.of(2025, 10, 2, 7, 0),
                        SleepQuality.GOOD
                ),
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 3, 23, 0),
                        LocalDateTime.of(2025, 10, 4, 7, 0),
                        SleepQuality.GOOD
                )
        );

        assertEquals(
                "Количество бессонных ночей: 1",
                new CountSleeplessNights().apply(sessions)
        );
    }

    @Test
    void shouldCountSleeplessNightsForPeriodLongerThanMonth() {
        List<SleepingSession> sessions = List.of(
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 1, 23, 0),
                        LocalDateTime.of(2025, 10, 2, 7, 0),
                        SleepQuality.GOOD
                ),
                new SleepingSession(
                        LocalDateTime.of(2025, 11, 1, 23, 0),
                        LocalDateTime.of(2025, 11, 2, 7, 0),
                        SleepQuality.GOOD
                )
        );

        assertEquals(
                "Количество бессонных ночей: 30",
                new CountSleeplessNights().apply(sessions)
        );
    }

    @Test
    void lateFirstSessionAndMorningSecondSession_givesZeroSleeplessNights() {
        List<SleepingSession> sessions = List.of(
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 1, 23, 30),
                        LocalDateTime.of(2025, 10, 2, 10, 0),
                        SleepQuality.GOOD
                ),
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 2, 11, 0),
                        LocalDateTime.of(2025, 10, 2, 11, 30),
                        SleepQuality.GOOD
                )
        );

        CountSleeplessNights function = new CountSleeplessNights();

        assertEquals(
                "Количество бессонных ночей: 0",
                function.apply(sessions)
        );
    }

    //ChronotypeFunction

    @Test
    void shouldDetermineOwlChronotype() {
        List<SleepingSession> sessions = List.of(
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 1, 23, 1),
                        LocalDateTime.of(2025, 10, 2, 10, 0),
                        SleepQuality.GOOD
                ),
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 2, 23, 45),
                        LocalDateTime.of(2025, 10, 3, 10, 30),
                        SleepQuality.GOOD
                ),
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 3, 21, 0),
                        LocalDateTime.of(2025, 10, 4, 6, 0),
                        SleepQuality.GOOD
                )
        );

        assertEquals(
                "Хронотип пользователя: Сова",
                new ChronotypeFunction().apply(sessions)
        );
    }

    @Test
    void shouldNotReturnDoveChronotype() {
        List<SleepingSession> sessions = List.of(
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 1, 19, 0),
                        LocalDateTime.of(2025, 10, 1, 20, 0),
                        SleepQuality.GOOD
                ),
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 1, 23, 45),
                        LocalDateTime.of(2025, 10, 2, 10, 30),
                        SleepQuality.GOOD
                )
        );

        assertEquals(
                "Хронотип пользователя: Сова",
                new ChronotypeFunction().apply(sessions)
        );
    }

    @Test
    void shouldDetermineLarkChronotype() {
        List<SleepingSession> sessions = List.of(
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 1, 21, 0),
                        LocalDateTime.of(2025, 10, 2, 6, 0),
                        SleepQuality.GOOD
                ),
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 2, 21, 30),
                        LocalDateTime.of(2025, 10, 3, 6, 30),
                        SleepQuality.GOOD
                ),
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 3, 23, 30),
                        LocalDateTime.of(2025, 10, 4, 10, 0),
                        SleepQuality.GOOD
                )
        );

        assertEquals(
                "Хронотип пользователя: Жаворонок",
                new ChronotypeFunction().apply(sessions)
        );
    }

    @Test
    void shouldDetermineDoveChronotype() {
        List<SleepingSession> sessions = List.of(
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 1, 21, 0),
                        LocalDateTime.of(2025, 10, 2, 1, 0),
                        SleepQuality.GOOD
                ),
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 2, 2, 0),
                        LocalDateTime.of(2025, 10, 2, 6, 0),
                        SleepQuality.GOOD
                ),
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 2, 23, 30),
                        LocalDateTime.of(2025, 10, 3, 10, 0),
                        SleepQuality.GOOD
                )
        );

        assertEquals(
                "Хронотип пользователя: Голубь",
                new ChronotypeFunction().apply(sessions)
        );
    }

    @Test
    void shouldDetermineDoveWhenChronotypeCountsAreEqual() {
        List<SleepingSession> sessions = List.of(
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 1, 23, 30),
                        LocalDateTime.of(2025, 10, 2, 10, 0),
                        SleepQuality.GOOD
                ),
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 2, 21, 0),
                        LocalDateTime.of(2025, 10, 3, 6, 0),
                        SleepQuality.GOOD
                )
        );

        assertEquals(
                "Хронотип пользователя: Голубь",
                new ChronotypeFunction().apply(sessions)
        );
    }

    @Test
    void midnightWakeUpSessionIsNotCountedAsNightSession() {
        List<SleepingSession> sessions = List.of(
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 1, 21, 0),
                        LocalDateTime.of(2025, 10, 2, 0, 0),
                        SleepQuality.GOOD),
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 2, 23, 30),
                        LocalDateTime.of(2025, 10, 3, 10, 0),
                        SleepQuality.GOOD)
        );

        assertEquals(
                "Хронотип пользователя: Сова",
                new ChronotypeFunction().apply(sessions)
        );
    }
}
