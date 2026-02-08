package ru.yandex.practicum.sleeptracker;

import org.junit.jupiter.api.Test;
import ru.yandex.practicum.sleeptracker.functions.SessionCounter;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Optional;

public class SleepTrackerAppTest {

    @Test
    void ShouldReturnEmpty() {
        String emptyString = "";
        String gibberishString = "fsafassafsa";
        String stringWithTypos = "01.10,25 23:15;02.10.25 07ю30;GOOD";

        Optional<SleepingSession> session1 = SleepTrackerApp.createSession(emptyString);
        Optional<SleepingSession> session2 = SleepTrackerApp.createSession(gibberishString);
        Optional<SleepingSession> session3 = SleepTrackerApp.createSession(stringWithTypos);

        Optional<SleepingSession> expectedSession = Optional.empty();

        assertEquals(session1,expectedSession);
        assertEquals(session2,expectedSession);
        assertEquals(session3,expectedSession);
    }

    @Test
    void ShouldReturnCorrectSession() {
        String correctString = "01.10.25 23:15;02.10.25 07:30;GOOD";
        Optional<SleepingSession> actualSession = SleepTrackerApp.createSession(correctString);

        SleepingSession correctSession = new SleepingSession("01.10.25 23:15",
                "02.10.25 07:30", "GOOD");
        Optional<SleepingSession> expectedSession = Optional.of(correctSession);

        assertEquals(actualSession,expectedSession);
    }
}