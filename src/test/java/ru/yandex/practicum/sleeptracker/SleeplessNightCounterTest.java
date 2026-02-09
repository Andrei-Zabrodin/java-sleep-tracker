package ru.yandex.practicum.sleeptracker;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

import ru.yandex.practicum.sleeptracker.functions.SleeplessNightCounter;
import java.util.ArrayList;
import java.util.List;

public class SleeplessNightCounterTest {

    private static final String DESCRIPTION = "Количество бессонных ночей: ";

    @Test
    void shouldBeZeroWhenEmptyList() {
        SleeplessNightCounter function = new SleeplessNightCounter();
        List<SleepingSession> sessions = new ArrayList<>();

        SleepAnalysisResult expectedResult = new SleepAnalysisResult(DESCRIPTION, 0);
        SleepAnalysisResult actualResult = function.apply(sessions);

        assertEquals(expectedResult, actualResult);
    }

    @Test
    void shouldCountCorrectlyWhenStartingBeforeNoon() {
        //учитываем предыдущую ночь, когда начало логирования до полудня
        SleeplessNightCounter function = new SleeplessNightCounter();
        SleepingSession session1 = new SleepingSession("02.10.25 06:10", "02.10.25 07:30",
                "GOOD");
        SleepingSession session2 = new SleepingSession("03.10.25 23:10", "04.10.25 08:30",
                "GOOD");
        SleepingSession session3 = new SleepingSession("04.10.25 22:00", "05.10.25 09:00",
                "NORMAL");

        List<SleepingSession> sessions = new ArrayList<>();
        sessions.add(session1);
        sessions.add(session2);
        sessions.add(session3);

        SleepAnalysisResult expectedResult = new SleepAnalysisResult(DESCRIPTION, 2);
        SleepAnalysisResult actualResult = function.apply(sessions);

        assertEquals(expectedResult, actualResult);
    }

    @Test
    void shouldCountCorrectlyWhenStartingAfterNoon() {
        //не учитываем предыдущую ночь, когда начало логирования после полудня
        SleeplessNightCounter function = new SleeplessNightCounter();
        SleepingSession session1 = new SleepingSession("02.10.25 13:10", "02.10.25 14:30",
                "GOOD");
        SleepingSession session2 = new SleepingSession("03.10.25 23:10", "04.10.25 08:30",
                "GOOD");
        SleepingSession session3 = new SleepingSession("04.10.25 22:00", "05.10.25 09:00",
                "NORMAL");

        List<SleepingSession> sessions = new ArrayList<>();
        sessions.add(session1);
        sessions.add(session2);
        sessions.add(session3);

        SleepAnalysisResult expectedResult = new SleepAnalysisResult(DESCRIPTION, 1);
        SleepAnalysisResult actualResult = function.apply(sessions);

        assertEquals(expectedResult, actualResult);
    }

    @Test
    void shouldCountCorrectlyGivenEmptyDays() {
        //дни/ночи, в которые не было логирования должны считаться бессонными,
        SleeplessNightCounter function = new SleeplessNightCounter();
        SleepingSession session1 = new SleepingSession("01.10.25 22:00", "02.10.25 07:30",
                "GOOD");
        SleepingSession session2 = new SleepingSession("03.10.25 23:10", "04.10.25 08:30",
                "GOOD");
        SleepingSession session3 = new SleepingSession("04.10.25 22:00", "05.10.25 09:00",
                "NORMAL");

        List<SleepingSession> sessions = new ArrayList<>();
        sessions.add(session1);
        sessions.add(session2);
        sessions.add(session3);

        SleepAnalysisResult expectedResult = new SleepAnalysisResult(DESCRIPTION, 1);
        SleepAnalysisResult actualResult = function.apply(sessions);

        assertEquals(expectedResult, actualResult);
    }

    @Test
    void shouldNotCountDuplicates() {
        // Если в одну ночь было несколько сессий, это не влияет на подсчёт бессонных ночей
        SleeplessNightCounter function = new SleeplessNightCounter();
        SleepingSession session1 = new SleepingSession("02.10.25 06:10", "02.10.25 07:30",
                "GOOD");
        SleepingSession session2 = new SleepingSession("02.10.25 23:10", "03.10.25 00:30",
                "GOOD");
        SleepingSession session3 = new SleepingSession("03.10.25 04:10", "03.10.25 08:30",
                "GOOD");
        SleepingSession session4 = new SleepingSession("03.10.25 23:10", "04.10.25 01:40",
                "GOOD");
        SleepingSession session5 = new SleepingSession("04.10.25 05:00", "04.10.25 09:00",
                "NORMAL");

        List<SleepingSession> sessions = new ArrayList<>();
        sessions.add(session1);
        sessions.add(session2);
        sessions.add(session3);
        sessions.add(session4);
        sessions.add(session5);

        SleepAnalysisResult expectedResult = new SleepAnalysisResult(DESCRIPTION, 1);
        SleepAnalysisResult actualResult = function.apply(sessions);

        assertEquals(expectedResult, actualResult);
    }

    @Test
    void shouldCountCorrectlyWhenFirstSessionStartsRightAfterMidnight() {
        //
        SleeplessNightCounter function = new SleeplessNightCounter();
        SleepingSession session1 = new SleepingSession("02.10.25 00:00", "02.10.25 07:30",
                "GOOD");
        SleepingSession session2 = new SleepingSession("03.10.25 06:10", "03.10.25 12:30",
                "GOOD");
        SleepingSession session3 = new SleepingSession("03.10.25 23:10", "04.10.25 01:40",
                "GOOD");

        List<SleepingSession> sessions = new ArrayList<>();
        sessions.add(session1);
        sessions.add(session2);
        sessions.add(session3);

        SleepAnalysisResult expectedResult = new SleepAnalysisResult(DESCRIPTION, 1);
        SleepAnalysisResult actualResult = function.apply(sessions);

        assertEquals(expectedResult, actualResult);
    }

    @Test
    void shouldCountCorrectlyWhenSessionsStartAndEndInDifferentMonths() {
        // Проверяем, что подсчёт бессонных ночей корректный даже если сессии начинают записываться в одном месяце,
        // а заканчивают в другом
        SleeplessNightCounter function = new SleeplessNightCounter();
        SleepingSession session1 = new SleepingSession("30.10.25 23:10", "31.10.25 07:30",
                "GOOD");
        SleepingSession session2 = new SleepingSession("31.10.25 21:10", "31.10.25 23:45",
                "GOOD");
        SleepingSession session3 = new SleepingSession("01.11.25 10:40", "01.11.25 14:50",
                "GOOD");
        SleepingSession session4 = new SleepingSession("01.11.25 22:40", "02.11.25 01:40",
                "GOOD");

        List<SleepingSession> sessions = new ArrayList<>();
        sessions.add(session1);
        sessions.add(session2);
        sessions.add(session3);
        sessions.add(session4);

        SleepAnalysisResult expectedResult = new SleepAnalysisResult(DESCRIPTION, 1);
        SleepAnalysisResult actualResult = function.apply(sessions);

        assertEquals(expectedResult, actualResult);
    }
}
