package ru.yandex.practicum.sleeptracker;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

import ru.yandex.practicum.sleeptracker.functions.UserCategorizer;
import java.util.ArrayList;
import java.util.List;

public class UserCategorizerTest {

    private static final String DESCRIPTION = "Ваш хронотип: ";

    @Test
    void ShouldBePidgeonWhenEmptyList() {
        UserCategorizer function = new UserCategorizer();
        List<SleepingSession> sessions = new ArrayList<>();

        SleepAnalysisResult expectedResult = new SleepAnalysisResult(DESCRIPTION, UserCategory.PIDGEON);
        SleepAnalysisResult actualResult = function.apply(sessions);

        assertEquals(expectedResult, actualResult);
    }

    @Test
    void ShouldBeLark() {
        UserCategorizer function = new UserCategorizer();
        SleepingSession session1 = new SleepingSession("01.10.25 21:15", "02.10.25 06:30",
                "GOOD");
        SleepingSession session2 = new SleepingSession("05.10.25 23:10", "06.10.25 08:30",
                "BAD");
        SleepingSession session3 = new SleepingSession("06.10.25 20:00", "07.10.25 05:30",
                "BAD");

        List<SleepingSession> sessions = new ArrayList<>();
        sessions.add(session1);
        sessions.add(session2);
        sessions.add(session3);

        SleepAnalysisResult expectedResult = new SleepAnalysisResult(DESCRIPTION, UserCategory.LARK);
        SleepAnalysisResult actualResult = function.apply(sessions);

        assertEquals(expectedResult, actualResult);
    }

    @Test
    void ShouldBePidgeonWhenEqualAmountOfEachSessionType() {
        UserCategorizer function = new UserCategorizer();
        //две совиные сессии
        SleepingSession session1 = new SleepingSession("01.10.25 23:15", "02.10.25 09:30",
                "GOOD");
        SleepingSession session2 = new SleepingSession("05.10.25 00:10", "06.10.25 10:30",
                "BAD");
        //две жаворонковые сессии
        SleepingSession session3 = new SleepingSession("06.10.25 20:00", "07.10.25 05:30",
                "GOOD");
        SleepingSession session4 = new SleepingSession("07.10.25 21:30", "08.10.25 06:30",
                "GOOD");

        List<SleepingSession> sessions = new ArrayList<>();
        sessions.add(session1);
        sessions.add(session2);
        sessions.add(session3);
        sessions.add(session4);

        SleepAnalysisResult expectedResult = new SleepAnalysisResult(DESCRIPTION, UserCategory.PIDGEON);
        SleepAnalysisResult actualResult = function.apply(sessions);

        assertEquals(expectedResult, actualResult);
    }
}
