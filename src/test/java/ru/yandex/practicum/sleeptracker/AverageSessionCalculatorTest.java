package ru.yandex.practicum.sleeptracker;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

import ru.yandex.practicum.sleeptracker.functions.AverageSessionCalculator;
import java.util.ArrayList;
import java.util.List;

public class AverageSessionCalculatorTest {

    private static final String DESCRIPTION = "Средняя продолжительность сессии сна (в минутах): ";

    @Test
    void shouldBeZeroWhenEmptyList() {
        AverageSessionCalculator function = new AverageSessionCalculator();
        List<SleepingSession> sessions = new ArrayList<>();

        SleepAnalysisResult expectedResult = new SleepAnalysisResult(DESCRIPTION, String.format("%.1f", 0.0));
        SleepAnalysisResult actualResult = function.apply(sessions);

        assertEquals(expectedResult, actualResult);
    }

    @Test
    void shouldBe572Minutes() {
        AverageSessionCalculator function = new AverageSessionCalculator();
        SleepingSession session1 = new SleepingSession("01.10.25 23:15", "02.10.25 07:30",
                "GOOD");
        SleepingSession session2 = new SleepingSession("05.10.25 23:10", "06.10.25 08:31",
                "GOOD");
        SleepingSession session3 = new SleepingSession("06.10.25 22:00", "07.10.25 09:00",
                "NORMAL");

        List<SleepingSession> sessions = new ArrayList<>();
        sessions.add(session1);
        sessions.add(session2);
        sessions.add(session3);

        SleepAnalysisResult expectedResult = new SleepAnalysisResult(DESCRIPTION, String.format("%.1f", 572.0));
        SleepAnalysisResult actualResult = function.apply(sessions);

        assertEquals(expectedResult, actualResult);
    }
}
