package ru.yandex.practicum.sleeptracker;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

import ru.yandex.practicum.sleeptracker.functions.BadSessionCounter;
import java.util.ArrayList;
import java.util.List;

public class BadSessionCounterTest {

    private static final String DESCRIPTION = "Количество сессий с плохим качеством сна: ";

    @Test
    void ShouldBeZeroWhenEmptyList() {
        BadSessionCounter function = new BadSessionCounter();
        List<SleepingSession> sessions = new ArrayList<>();

        SleepAnalysisResult expectedResult = new SleepAnalysisResult(DESCRIPTION, 0);
        SleepAnalysisResult actualResult = function.apply(sessions);

        assertEquals(expectedResult, actualResult);
    }

    @Test
    void ShouldBeTwoBadSessions() {
        BadSessionCounter function = new BadSessionCounter();
        SleepingSession session1 = new SleepingSession("01.10.25 23:15", "02.10.25 07:30",
                "GOOD");
        SleepingSession session2 = new SleepingSession("05.10.25 23:10", "06.10.25 08:30",
                "BAD");
        SleepingSession session3 = new SleepingSession("06.10.25 22:00", "07.10.25 09:00",
                "BAD");

        List<SleepingSession> sessions = new ArrayList<>();
        sessions.add(session1);
        sessions.add(session2);
        sessions.add(session3);

        SleepAnalysisResult expectedResult = new SleepAnalysisResult(DESCRIPTION, 2);
        SleepAnalysisResult actualResult = function.apply(sessions);

        assertEquals(expectedResult, actualResult);
    }
}
