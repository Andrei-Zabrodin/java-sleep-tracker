package ru.yandex.practicum.sleeptracker;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

import ru.yandex.practicum.sleeptracker.functions.LongestSessionCalculator;
import java.util.ArrayList;
import java.util.List;

public class LongestSessionCalculatorTest {

    private static final String DESCRIPTION = "Самая длинная сессия сна (в минутах): ";

    @Test
    void shouldBeZeroWhenEmptyList() {
        LongestSessionCalculator function = new LongestSessionCalculator();
        List<SleepingSession> sessions = new ArrayList<>();

        SleepAnalysisResult expectedResult = new SleepAnalysisResult(DESCRIPTION, 0L);
        SleepAnalysisResult actualResult = function.apply(sessions);

        assertEquals(expectedResult, actualResult);
    }

    @Test
    void shouldBe660Minutes() {
        LongestSessionCalculator function = new LongestSessionCalculator();
        SleepingSession session1 = new SleepingSession("01.10.25 23:15", "02.10.25 07:30",
                "GOOD");
        SleepingSession session2 = new SleepingSession("05.10.25 23:10", "06.10.25 08:30",
                "GOOD");
        SleepingSession session3 = new SleepingSession("06.10.25 22:00", "07.10.25 09:00",
                "NORMAL");

        List<SleepingSession> sessions = new ArrayList<>();
        sessions.add(session1);
        sessions.add(session2);
        sessions.add(session3);

        SleepAnalysisResult expectedResult = new SleepAnalysisResult(DESCRIPTION, 660L);
        SleepAnalysisResult actualResult = function.apply(sessions);

        assertEquals(expectedResult, actualResult);
    }
}
