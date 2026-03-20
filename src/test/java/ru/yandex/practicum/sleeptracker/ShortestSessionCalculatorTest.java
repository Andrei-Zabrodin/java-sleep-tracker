package ru.yandex.practicum.sleeptracker;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

import ru.yandex.practicum.sleeptracker.functions.ShortestSessionCalculator;
import java.util.ArrayList;
import java.util.List;

public class ShortestSessionCalculatorTest {

    private static final String DESCRIPTION = "Самая короткая сессия сна (в минутах): ";

    @Test
    void shouldBeZeroWhenEmptyList() {
        ShortestSessionCalculator function = new ShortestSessionCalculator();
        List<SleepingSession> sessions = new ArrayList<>();

        SleepAnalysisResult expectedResult = new SleepAnalysisResult(DESCRIPTION, 0L);
        SleepAnalysisResult actualResult = function.apply(sessions);

        assertEquals(expectedResult, actualResult);
    }

    @Test
    void shouldBe495Minutes() {
        ShortestSessionCalculator function = new ShortestSessionCalculator();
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

        SleepAnalysisResult expectedResult = new SleepAnalysisResult(DESCRIPTION, 495L);
        SleepAnalysisResult actualResult = function.apply(sessions);

        assertEquals(expectedResult, actualResult);
    }
}
